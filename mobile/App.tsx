import { useEffect, useState } from 'react';
import { Alert, FlatList, Pressable, SafeAreaView, StyleSheet, Text, TextInput, View } from 'react-native';
import AsyncStorage from '@react-native-async-storage/async-storage';
import * as Notifications from 'expo-notifications';
import { api, setToken } from './src/services/api';

type User = {
  nome: string;
  role: string;
};

type Resumo = {
  alunoId: number;
  aluno: string;
  turma: string;
  totalFaltas: number;
  totalAulasPrevistas: number;
  percentualFaltas: number;
  emRisco: boolean;
};

export default function App() {
  const [email, setEmail] = useState('responsavel@musica.com');
  const [senha, setSenha] = useState('123456');
  const [user, setUser] = useState<User | null>(null);
  const [resumo, setResumo] = useState<Resumo[]>([]);
  const [carregando, setCarregando] = useState(false);

  useEffect(() => {
    restaurarSessao();
  }, []);

  async function restaurarSessao() {
    const token = await AsyncStorage.getItem('token');
    const rawUser = await AsyncStorage.getItem('user');
    const rawResumo = await AsyncStorage.getItem('resumo');

    if (token && rawUser) {
      setToken(token);
      setUser(JSON.parse(rawUser));
    }

    if (rawResumo) {
      setResumo(JSON.parse(rawResumo));
    }
  }

  async function login() {
    try {
      setCarregando(true);
      const { data } = await api.post('/auth/login', { email, senha });
      const usuario = { nome: data.nome, role: data.role };
      await AsyncStorage.setItem('token', data.token);
      await AsyncStorage.setItem('user', JSON.stringify(usuario));
      setToken(data.token);
      setUser(usuario);
    } catch {
      Alert.alert('Login', 'Email ou senha invalidos.');
    } finally {
      setCarregando(false);
    }
  }

  async function carregarResumo() {
    try {
      setCarregando(true);
      const { data } = await api.get('/dashboard/turmas/1/faltas');
      setResumo(data);
      await AsyncStorage.setItem('resumo', JSON.stringify(data));

      if (data.some((item: Resumo) => item.emRisco)) {
        await Notifications.requestPermissionsAsync();
        await Notifications.scheduleNotificationAsync({
          content: {
            title: 'Alerta de faltas',
            body: 'Existe aluno com 25% ou mais de faltas.',
          },
          trigger: null,
        });
      }
    } catch {
      Alert.alert('Offline', 'Mostrando os ultimos dados salvos no aparelho.');
    } finally {
      setCarregando(false);
    }
  }

  async function sair() {
    await AsyncStorage.multiRemove(['token', 'user']);
    setUser(null);
  }

  if (!user) {
    return (
      <SafeAreaView style={styles.container}>
        <View style={styles.card}>
          <Text style={styles.title}>Escola de Musica</Text>
          <Text style={styles.subtitle}>Consulta de faltas</Text>
          <TextInput style={styles.input} value={email} onChangeText={setEmail} autoCapitalize="none" />
          <TextInput style={styles.input} value={senha} onChangeText={setSenha} secureTextEntry />
          <Pressable style={styles.button} onPress={login} disabled={carregando}>
            <Text style={styles.buttonText}>{carregando ? 'Entrando...' : 'Entrar'}</Text>
          </Pressable>
        </View>
      </SafeAreaView>
    );
  }

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.header}>
        <View>
          <Text style={styles.title}>Faltas</Text>
          <Text style={styles.subtitle}>{user.nome} - {user.role}</Text>
        </View>
        <Pressable onPress={sair}>
          <Text style={styles.link}>Sair</Text>
        </Pressable>
      </View>

      <Pressable style={styles.button} onPress={carregarResumo} disabled={carregando}>
        <Text style={styles.buttonText}>{carregando ? 'Atualizando...' : 'Atualizar resumo'}</Text>
      </Pressable>

      <FlatList
        data={resumo}
        keyExtractor={(item) => String(item.alunoId)}
        contentContainerStyle={styles.list}
        ListEmptyComponent={<Text style={styles.empty}>Nenhum dado carregado.</Text>}
        renderItem={({ item }) => (
          <View style={[styles.row, item.emRisco && styles.risk]}>
            <Text style={styles.rowTitle}>{item.aluno}</Text>
            <Text>{item.turma}</Text>
            <Text>{item.totalFaltas}/{item.totalAulasPrevistas} faltas - {item.percentualFaltas}%</Text>
            <Text style={item.emRisco ? styles.riskText : styles.okText}>
              {item.emRisco ? 'Risco de reprovacao' : 'Regular'}
            </Text>
          </View>
        )}
      />
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#f5f7fb',
    padding: 20,
  },
  card: {
    marginTop: 80,
    backgroundColor: '#ffffff',
    borderRadius: 8,
    padding: 20,
  },
  header: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    marginBottom: 20,
  },
  title: {
    color: '#172033',
    fontSize: 24,
    fontWeight: '700',
  },
  subtitle: {
    color: '#607086',
    marginTop: 4,
  },
  input: {
    backgroundColor: '#ffffff',
    borderColor: '#d7deea',
    borderRadius: 6,
    borderWidth: 1,
    marginTop: 14,
    padding: 12,
  },
  button: {
    alignItems: 'center',
    backgroundColor: '#047857',
    borderRadius: 6,
    marginTop: 16,
    padding: 14,
  },
  buttonText: {
    color: '#ffffff',
    fontWeight: '700',
  },
  link: {
    color: '#047857',
    fontWeight: '700',
  },
  list: {
    gap: 12,
    paddingTop: 18,
  },
  row: {
    backgroundColor: '#ffffff',
    borderRadius: 8,
    padding: 14,
  },
  rowTitle: {
    fontSize: 16,
    fontWeight: '700',
    marginBottom: 4,
  },
  risk: {
    backgroundColor: '#fff1f2',
  },
  riskText: {
    color: '#be123c',
    fontWeight: '700',
    marginTop: 6,
  },
  okText: {
    color: '#047857',
    fontWeight: '700',
    marginTop: 6,
  },
  empty: {
    color: '#607086',
    textAlign: 'center',
  },
});

