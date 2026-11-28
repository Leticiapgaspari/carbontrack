import { useState } from 'react'
import { organizacoes } from '../data/data'
import { AuthContext } from './auth-context'

export function AuthProvider({ children }) {
  const [currentOrg, setCurrentOrg] = useState(() => {
    const stored = localStorage.getItem('carbontrack_org')
    if (stored) {
      try {
        return JSON.parse(stored)
      } catch {
        return null
      }
    }
    return null
  })

  const login = (email, senha) => {
    const org = organizacoes.find(
      (o) => o.email === email && o.senha === senha
    )
    if (org) {
      setCurrentOrg(org)
      localStorage.setItem('carbontrack_org', JSON.stringify(org))
      return { success: true }
    }
    return { success: false, error: 'E-mail ou senha incorretos.' }
  }

  const register = (dados) => {
    const newOrg = {
      id: Date.now(),
      nome: dados.nome,
      tipo: dados.tipo,
      cnpj: dados.cnpj,
      email: dados.email,
      senha: dados.senha,
      statusConta: 'Ativa',
    }
    organizacoes.push(newOrg)
    setCurrentOrg(newOrg)
    localStorage.setItem('carbontrack_org', JSON.stringify(newOrg))
    return { success: true }
  }

  const logout = () => {
    setCurrentOrg(null)
    localStorage.removeItem('carbontrack_org')
  }

  return (
    <AuthContext.Provider value={{ currentOrg, login, register, logout }}>
      {children}
    </AuthContext.Provider>
  )
}
