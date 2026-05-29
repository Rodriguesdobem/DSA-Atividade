import { useState } from 'react';
import { useForm } from 'react-hook-form';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../contexts/AuthContext';

type FormData = {
  email: string;
  senha: string;
};

export function LoginPage() {
  const { register, handleSubmit } = useForm<FormData>({
    defaultValues: { email: 'admin@musica.com', senha: '123456' },
  });
  const { login } = useAuth();
  const navigate = useNavigate();
  const [erro, setErro] = useState('');

  async function onSubmit(data: FormData) {
    try {
      setErro('');
      await login(data.email, data.senha);
      navigate('/');
    } catch {
      setErro('Email ou senha invalidos.');
    }
  }

  return (
    <main className="grid min-h-screen place-items-center px-4">
      <form onSubmit={handleSubmit(onSubmit)} className="w-full max-w-sm rounded-lg bg-white p-6 shadow-sm">
        <h1 className="text-2xl font-semibold">Escola de Musica</h1>
        <p className="mt-1 text-sm text-slate-600">Sistema de gerenciamento de faltas</p>

        <label className="mt-6 block text-sm font-medium">Email</label>
        <input className="mt-1 w-full rounded-md border px-3 py-2" {...register('email', { required: true })} />

        <label className="mt-4 block text-sm font-medium">Senha</label>
        <input className="mt-1 w-full rounded-md border px-3 py-2" type="password" {...register('senha', { required: true })} />

        {erro && <p className="mt-3 text-sm text-red-600">{erro}</p>}

        <button className="mt-6 w-full rounded-md bg-emerald-700 px-4 py-2 font-medium text-white" type="submit">
          Entrar
        </button>
      </form>
    </main>
  );
}

