import React, {useState} from "react";
import { View, TextInput, Button, Text } from "react-native";
import Toast from "react-native-toast-message";
import { useAuth } from "../auth";

export default function LoginScreen(){
  const {login} = useAuth();
  const [u,setU]=useState(""); const [p,setP]=useState("");
  const onSubmit = async ()=>{
    const ok = await login(u,p);
    if(!ok) Toast.show({type:"error", text1:"Falha no login"});
    else Toast.show({type:"success", text1:"Bem-vindo!"});
  };
  return (
    <View style={{padding:16, gap:12}}>
      <Text style={{fontSize:20,fontWeight:"700"}}>Entrar</Text>
      <TextInput placeholder="Usuário" value={u} onChangeText={setU}
        autoCapitalize="none" style={{borderWidth:1,padding:12,borderRadius:8}}/>
      <TextInput placeholder="Senha" value={p} onChangeText={setP} secureTextEntry
        style={{borderWidth:1,padding:12,borderRadius:8}}/>
      <Button title="Login" onPress={onSubmit}/>
      <Toast />
    </View>
  );
}
