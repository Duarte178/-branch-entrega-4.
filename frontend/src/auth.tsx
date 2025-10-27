import React, {createContext, useContext, useState, useEffect} from "react";
import AsyncStorage from "@react-native-async-storage/async-storage";
import { api } from "./api";

type AuthCtx = {
  token: string|null;
  login: (u:string,p:string)=>Promise<boolean>;
  logout: ()=>Promise<void>;
};
const Ctx = createContext<AuthCtx>(null!);
export const useAuth = ()=>useContext(Ctx);

export const AuthProvider: React.FC<{children: React.ReactNode}> = ({children})=>{
  const [token, setToken] = useState<string|null>(null);
  useEffect(()=>{ AsyncStorage.getItem("token").then(setToken) },[]);

  const login = async (username:string, password:string)=>{
    try{
      const {data} = await api.post("/auth/login",{username,password});
      await AsyncStorage.setItem("token", data.token);
      setToken(data.token);
      return true;
    }catch(e){ return false; }
  };

  const logout = async ()=>{ await AsyncStorage.removeItem("token"); setToken(null); };
  return <Ctx.Provider value={{token, login, logout}}>{children}</Ctx.Provider>
}
