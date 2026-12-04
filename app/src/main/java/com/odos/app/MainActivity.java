package com.odos.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.*;
import android.view.*;
import android.widget.*;
import java.io.*;
import android.util.Base64;

public class MainActivity extends Activity {
  WebView web; String pendingName="document", pendingMime="application/octet-stream", pendingBase64="";
  static final int CREATE_FILE=71, PICK_FILE=72;
  @Override public void onCreate(Bundle b){super.onCreate(b);
    web=new WebView(this); setContentView(web);
    WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(true); s.setAllowContentAccess(true);
    web.setWebViewClient(new WebViewClient(){
      @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){ Uri u=r.getUrl(); if("https".equals(u.getScheme()) && u.getHost()!=null && u.getHost().equals("wa.me")){startActivity(new Intent(Intent.ACTION_VIEW,u));return true;} return false; }
    });
    web.setWebChromeClient(new WebChromeClient(){
      @Override public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams params){
        Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT); i.addCategory(Intent.CATEGORY_OPENABLE); i.setType("application/json"); startActivityForResult(i,PICK_FILE); fileCallback=cb; return true;
      }
    });
    web.addJavascriptInterface(new Object(){ @JavascriptInterface public void save(String name,String mime,String data){runOnUiThread(()->{pendingName=name;pendingMime=mime;pendingBase64=data;Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType(mime==null||mime.isEmpty()?"application/octet-stream":mime);i.putExtra(Intent.EXTRA_TITLE,name);startActivityForResult(i,CREATE_FILE);});}},"AndroidDownloads");
    web.loadUrl("file:///android_asset/index.html");
  }
  ValueCallback<Uri[]> fileCallback;
  @Override protected void onActivityResult(int req,int res,Intent data){super.onActivityResult(req,res,data);
    if(req==CREATE_FILE && res==RESULT_OK && data!=null){try(OutputStream o=getContentResolver().openOutputStream(data.getData())){o.write(Base64.decode(pendingBase64,Base64.DEFAULT));Toast.makeText(this,"Documento guardado",Toast.LENGTH_SHORT).show();}catch(Exception e){Toast.makeText(this,"No se pudo guardar el archivo",Toast.LENGTH_LONG).show();}}
    if(req==PICK_FILE && fileCallback!=null){Uri[] result=(res==RESULT_OK&&data!=null)?new Uri[]{data.getData()}:null;fileCallback.onReceiveValue(result);fileCallback=null;}
  }
  @Override public void onBackPressed(){if(web!=null&&web.canGoBack())web.goBack();else super.onBackPressed();}
}
