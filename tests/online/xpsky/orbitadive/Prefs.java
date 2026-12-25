package online.xpsky.orbitadive;
import java.util.*;
final class Prefs{final Map<String,String> m=new HashMap<>();String get(String k,String d){return m.getOrDefault(k,d);}int getInt(String k,int d){return Integer.parseInt(get(k,Integer.toString(d)));}void put(String k,String v){m.put(k,v);}String secret(String k){return get(k,"");}void setSecret(String k,String v){put(k,v);}}
