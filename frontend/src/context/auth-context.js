import { createContext } from 'react'

// Objeto do contexto em arquivo próprio: AuthContext.jsx exporta só o
// componente AuthProvider (regra react-refresh/only-export-components).
export const AuthContext = createContext(null)
