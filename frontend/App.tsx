import React from "react";
import { NavigationContainer } from "@react-navigation/native";
import { createNativeStackNavigator } from "@react-navigation/native-stack";
import { AuthProvider, useAuth } from "./src/auth";
import LoginScreen from "./src/screens/LoginScreen";
import DashboardScreen from "./src/screens/DashboardScreen";

const Stack = createNativeStackNavigator();
function Router(){
  const {token} = useAuth();
  return (
    <NavigationContainer>
      <Stack.Navigator>
        {!token ? (
          <Stack.Screen name="Login" component={LoginScreen} options={{headerShown:false}}/>
        ) : (
          <Stack.Screen name="Dashboard" component={DashboardScreen}/>
        )}
      </Stack.Navigator>
    </NavigationContainer>
  );
}
export default function App(){ return (<AuthProvider><Router/></AuthProvider>); }
