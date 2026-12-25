package online.xpsky.orbitadive;
import android.content.*;
import android.security.keystore.*;
import android.util.Base64;
import javax.crypto.*;
import javax.crypto.spec.GCMParameterSpec;
import java.security.KeyStore;
final class Prefs {
 final SharedPreferences prefs; Prefs(Context c){prefs=c.getSharedPreferences("dive_settings",Context.MODE_PRIVATE);}
 int getInt(String k,int d){return prefs.getInt(k,d);}
 String get(String k,String d){return prefs.getString(k,d);}
 boolean getBool(String k,boolean d){return prefs.getBoolean(k,d);}
 void put(String k,String v){prefs.edit().putString(k,v).apply();}
 void putInt(String k,int v){prefs.edit().putInt(k,v).apply();}
 void putBool(String k,boolean v){prefs.edit().putBoolean(k,v).apply();}
 private javax.crypto.SecretKey key() throws Exception {KeyStore ks=KeyStore.getInstance("AndroidKeyStore"); ks.load(null); String alias="orbita_dive_api_aes"; if(!ks.containsAlias(alias)){KeyGenerator kg=KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES,"AndroidKeyStore");kg.init(new KeyGenParameterSpec.Builder(alias,KeyProperties.PURPOSE_ENCRYPT|KeyProperties.PURPOSE_DECRYPT).setBlockModes(KeyProperties.BLOCK_MODE_GCM).setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE).build());kg.generateKey();}return ((KeyStore.SecretKeyEntry)ks.getEntry(alias,null)).getSecretKey();}
 void setSecret(String k,String s) throws Exception {if(s.isEmpty()){if(!prefs.edit().remove("sealed_"+k).commit())throw new SecurityException("Falha ao salvar.");return;}Cipher c=Cipher.getInstance("AES/GCM/NoPadding");c.init(Cipher.ENCRYPT_MODE,key());byte[] iv=c.getIV();byte[] v=c.doFinal(s.getBytes(java.nio.charset.StandardCharsets.UTF_8));if(!prefs.edit().putString("sealed_"+k,Base64.encodeToString(iv,Base64.NO_WRAP)+":"+Base64.encodeToString(v,Base64.NO_WRAP)).commit())throw new SecurityException("Falha ao salvar.");}
 String secret(String k) throws Exception {String s=get("sealed_"+k,"");if(s.isEmpty())return "";String[] v=s.split(":");if(v.length!=2)throw new SecurityException("Chave inválida");Cipher c=Cipher.getInstance("AES/GCM/NoPadding");c.init(Cipher.DECRYPT_MODE,key(),new GCMParameterSpec(128,Base64.decode(v[0],Base64.NO_WRAP)));return new String(c.doFinal(Base64.decode(v[1],Base64.NO_WRAP)),java.nio.charset.StandardCharsets.UTF_8);}
}
