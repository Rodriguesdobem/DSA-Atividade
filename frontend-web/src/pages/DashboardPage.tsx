import { useEffect, useState } from 'react';
import { useForm } from 'react-hook-form';
import { useAuth } from '../contexts/AuthContext';
import { api } from '../services/api';

type Aluno = {
  id: number;
  nome: string;
};

type Turma = {
  id: number;
  nome: string;
  instrumento: string;
  professor: string;
  totalAlunos: number;
  totalAulasPrevistas: number;
};

type Referencia = {
  id: number;
  nome: string;
};

type Resumo = {
  alunoId: number;
  aluno: string;
  turmaId: number;
  turma: string;
  totalFaltas: number;
  totalAulasPrevistas: number;
  percentualFaltas: number;
  emRisco: boolean;
};

type FaltaForm = {
  alunoId: string;
  turmaId: string;
  professorId: string;
  dataAula: string;
  observacao: string;
};

type AlunoForm = {
  nome: string;
  dataNascimento: string;
};

type TurmaForm = {
  nome: string;
  instrumentoId: string;
  professorId: string;
  alunoIds: string;
  totalAulasPrevistas: string;
};

export function DashboardPage() {
  const { user, logout } = useAuth();
  const faltaForm = useForm<FaltaForm>({
    defaultValues: { professorId: '1', dataAula: new Date().toISOString().slice(0, 10) },
  });
  const alunoForm = useForm<AlunoForm>();
  const turmaForm = useForm<TurmaForm>({ defaultValues: { totalAulasPrevistas: '40' } });
  const [alunos, setAlunos] = useState<Aluno[]>([]);
  const [turmas, setTurmas] = useState<Turma[]>([]);
  const [instrumentos, setInstrumentos] = useState<Referencia[]>([]);
  const [professores, setProfessores] = useState<Referencia[]>([]);
  const [resumo, setResumo] = useState<Resumo[]>([]);
  const [mensagem, setMensagem] = useState('');

  async function carregarDados() {
    const [alunosResponse, turmasResponse, instrumentosResponse, professoresResponse] = await Promise.all([
      api.get('/alunos'),
      api.get('/turmas'),
      api.get('/instrumentos'),
      api.get('/professores'),
    ]);
    setAlunos(alunosResponse.data);
    setTurmas(turmasResponse.data);
    setInstrumentos(instrumentosResponse.data);
    setProfessores(professoresResponse.data);

    if (turmasResponse.data[0]) {
      const resumoResponse = await api.get(`/dashboard/turmas/${turmasResponse.data[0].id}/faltas`);
      setResumo(resumoResponse.data);
    }
  }

  useEffect(() => {
    carregarDados().catch(() => setMensagem('Nao foi possivel carregar os dados.'));
  }, []);

  async function registrarFalta(data: FaltaForm) {
    await api.post('/faltas', {
      alunoId: Number(data.alunoId),
      turmaId: Number(data.turmaId),
      professorId: Number(data.professorId),
      dataAula: data.dataAula,
      observacao: data.observacao,
    });
    setMensagem('Falta registrada com sucesso.');
    faltaForm.reset({ professorId: '1', dataAula: new Date().toISOString().slice(0, 10), observacao: '' });
    await carregarDados();
  }

  async function criarAluno(data: AlunoForm) {
    await api.post('/alunos', {
      nome: data.nome,
      dataNascimento: data.dataNascimento || null,
    });
    alunoForm.reset();
    setMensagem('Aluno cadastrado com sucesso.');
    await carregarDados();
  }

  async function criarTurma(data: TurmaForm) {
    await api.post('/turmas', {
      nome: data.nome,
      instrumentoId: Number(data.instrumentoId),
      professorId: Number(data.professorId),
      alunoIds: (data.alunoIds ?? '').split(',').map((id) => Number(id.trim())).filter(Boolean),
      totalAulasPrevistas: Number(data.totalAulasPrevistas || 40),
    });
    turmaForm.reset({ totalAulasPrevistas: '40' });
    setMensagem('Turma cadastrada com sucesso.');
    await carregarDados();
  }

  return (
    <main className="mx-auto max-w-6xl px-4 py-6">
      <header className="flex flex-wrap items-center justify-between gap-3">
        <div>
          <h1 className="text-2xl font-semibold">Dashboard de Faltas</h1>
          <p className="text-sm text-slate-600">{user?.nome} - {user?.role}</p>
        </div>
        <button onClick={logout} className="rounded-md border px-4 py-2 text-sm">Sair</button>
      </header>

      <section className="mt-6 grid gap-4 md:grid-cols-3">
        <div className="rounded-lg bg-white p-4 shadow-sm">
          <p className="text-sm text-slate-600">Alunos</p>
          <strong className="text-3xl">{alunos.length}</strong>
        </div>
        <div className="rounded-lg bg-white p-4 shadow-sm">
          <p className="text-sm text-slate-600">Turmas</p>
          <strong className="text-3xl">{turmas.length}</strong>
        </div>
        <div className="rounded-lg bg-white p-4 shadow-sm">
          <p className="text-sm text-slate-600">Alunos em risco</p>
          <strong className="text-3xl text-red-700">{resumo.filter((item) => item.emRisco).length}</strong>
        </div>
      </section>

      <section className="mt-6 grid gap-6 lg:grid-cols-[360px_1fr]">
        <div className="space-y-6">
        <form onSubmit={alunoForm.handleSubmit(criarAluno)} className="rounded-lg bg-white p-4 shadow-sm">
          <h2 className="text-lg font-semibold">Cadastrar aluno</h2>

          <label className="mt-4 block text-sm font-medium">Nome</label>
          <input className="mt-1 w-full rounded-md border px-3 py-2" {...alunoForm.register('nome', { required: true })} />

          <label className="mt-4 block text-sm font-medium">Data de nascimento</label>
          <input className="mt-1 w-full rounded-md border px-3 py-2" type="date" {...alunoForm.register('dataNascimento')} />

          <button className="mt-5 w-full rounded-md bg-slate-800 px-4 py-2 font-medium text-white" type="submit">
            Salvar aluno
          </button>
        </form>

        <form onSubmit={turmaForm.handleSubmit(criarTurma)} className="rounded-lg bg-white p-4 shadow-sm">
          <h2 className="text-lg font-semibold">Cadastrar turma</h2>

          <label className="mt-4 block text-sm font-medium">Nome</label>
          <input className="mt-1 w-full rounded-md border px-3 py-2" {...turmaForm.register('nome', { required: true })} />

          <label className="mt-4 block text-sm font-medium">Instrumento</label>
          <select className="mt-1 w-full rounded-md border px-3 py-2" {...turmaForm.register('instrumentoId', { required: true })}>
            <option value="">Selecione</option>
            {instrumentos.map((item) => <option key={item.id} value={item.id}>{item.nome}</option>)}
          </select>

          <label className="mt-4 block text-sm font-medium">Professor</label>
          <select className="mt-1 w-full rounded-md border px-3 py-2" {...turmaForm.register('professorId', { required: true })}>
            <option value="">Selecione</option>
            {professores.map((item) => <option key={item.id} value={item.id}>{item.nome}</option>)}
          </select>

          <label className="mt-4 block text-sm font-medium">IDs dos alunos</label>
          <input className="mt-1 w-full rounded-md border px-3 py-2" placeholder="1, 2, 3" {...turmaForm.register('alunoIds')} />

          <label className="mt-4 block text-sm font-medium">Aulas previstas</label>
          <input className="mt-1 w-full rounded-md border px-3 py-2" type="number" {...turmaForm.register('totalAulasPrevistas')} />

          <button className="mt-5 w-full rounded-md bg-slate-800 px-4 py-2 font-medium text-white" type="submit">
            Salvar turma
          </button>
        </form>

        <form onSubmit={faltaForm.handleSubmit(registrarFalta)} className="rounded-lg bg-white p-4 shadow-sm">
          <h2 className="text-lg font-semibold">Registrar falta</h2>

          <label className="mt-4 block text-sm font-medium">Aluno</label>
          <select className="mt-1 w-full rounded-md border px-3 py-2" {...faltaForm.register('alunoId', { required: true })}>
            <option value="">Selecione</option>
            {alunos.map((aluno) => <option key={aluno.id} value={aluno.id}>{aluno.nome}</option>)}
          </select>

          <label className="mt-4 block text-sm font-medium">Turma</label>
          <select className="mt-1 w-full rounded-md border px-3 py-2" {...faltaForm.register('turmaId', { required: true })}>
            <option value="">Selecione</option>
            {turmas.map((turma) => <option key={turma.id} value={turma.id}>{turma.nome}</option>)}
          </select>

          <label className="mt-4 block text-sm font-medium">Professor ID</label>
          <input className="mt-1 w-full rounded-md border px-3 py-2" {...faltaForm.register('professorId', { required: true })} />

          <label className="mt-4 block text-sm font-medium">Data da aula</label>
          <input className="mt-1 w-full rounded-md border px-3 py-2" type="date" {...faltaForm.register('dataAula', { required: true })} />

          <label className="mt-4 block text-sm font-medium">Observacao</label>
          <input className="mt-1 w-full rounded-md border px-3 py-2" {...faltaForm.register('observacao')} />

          <button className="mt-5 w-full rounded-md bg-emerald-700 px-4 py-2 font-medium text-white" type="submit">
            Salvar falta
          </button>

          {mensagem && <p className="mt-3 text-sm text-slate-700">{mensagem}</p>}
        </form>
        </div>

        <div className="overflow-hidden rounded-lg bg-white shadow-sm">
          <div className="border-b p-4">
            <h2 className="text-lg font-semibold">Resumo de faltas</h2>
          </div>
          <div className="overflow-x-auto">
            <table className="w-full min-w-[640px] text-left text-sm">
              <thead className="bg-slate-100">
                <tr>
                  <th className="p-3">Aluno</th>
                  <th className="p-3">Turma</th>
                  <th className="p-3">Faltas</th>
                  <th className="p-3">Percentual</th>
                  <th className="p-3">Status</th>
                </tr>
              </thead>
              <tbody>
                {resumo.map((item) => (
                  <tr key={`${item.alunoId}-${item.turmaId}`} className={item.emRisco ? 'bg-red-50' : ''}>
                    <td className="p-3">{item.aluno}</td>
                    <td className="p-3">{item.turma}</td>
                    <td className="p-3">{item.totalFaltas}/{item.totalAulasPrevistas}</td>
                    <td className="p-3">{item.percentualFaltas}%</td>
                    <td className="p-3">{item.emRisco ? 'Risco de reprovacao' : 'Regular'}</td>
                  </tr>
                ))}
                {resumo.length === 0 && (
                  <tr>
                    <td className="p-4 text-slate-500" colSpan={5}>Nenhum resumo disponivel.</td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        </div>
      </section>
    </main>
  );
}
