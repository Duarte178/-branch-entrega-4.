import React, {useEffect, useState} from "react";
import { View, Text, ScrollView, RefreshControl } from "react-native";
import { api } from "../api";
import { VictoryLine, VictoryChart, VictoryTheme } from "victory-native";

type Reading = { id:number; sensorId:string; value:number; unit?:string; createdAt:string; };

export default function DashboardScreen(){
  const [data,setData]=useState<Reading[]>([]);
  const [loading,setLoading]=useState(false);

  const load = async ()=>{
    setLoading(true);
    try{ const res = await api.get("/api/readings?limit=100"); setData(res.data); }
    finally { setLoading(false); }
  };
  useEffect(()=>{ load() },[]);

  const bySensor = data.reduce<Record<string,Reading[]>>((acc,r)=>{
    acc[r.sensorId] = acc[r.sensorId]||[]; acc[r.sensorId].push(r); return acc;
  },{});

  return (
    <ScrollView style={{padding:16}}
      refreshControl={<RefreshControl refreshing={loading} onRefresh={load}/>}>

      <Text style={{fontSize:22,fontWeight:"700", marginBottom:12}}>Dashboard</Text>

      <View style={{flexDirection:"row", flexWrap:"wrap", gap:12}}>
        {Object.entries(bySensor).map(([sensorId, readings])=>{
          const series = readings.slice(0,30).reverse().map((r,i)=>({x:i, y:r.value}));
          const last = readings[0];
          return (
            <View key={sensorId}
              style={{width:"48%", borderWidth:1, borderRadius:12, padding:10}}>
              <Text style={{fontWeight:"700"}}>{sensorId}</Text>
              <Text style={{marginBottom:6}}>Atual: {last?.value} {last?.unit||""}</Text>
              <VictoryChart theme={VictoryTheme.material} height={160} padding={{left:40, right:20, top:20, bottom:30}}>
                <VictoryLine data={series}/>
              </VictoryChart>
            </View>
          );
        })}
      </View>
    </ScrollView>
  );
}
