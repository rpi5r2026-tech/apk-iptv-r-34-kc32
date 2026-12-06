package com.web2apk.appjifom;
import android.app.Activity;import android.os.Bundle;import android.view.View;import android.webkit.*;
public class MainActivity extends Activity{
  WebView w;View cv;WebChromeClient.CustomViewCallback cb;
  @Override protected void onCreate(Bundle b){
    super.onCreate(b);w=new WebView(this);setContentView(w);
    WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);
    s.setMediaPlaybackRequiresUserGesture(false);s.setAllowFileAccess(true);
    s.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
    w.setWebViewClient(new WebViewClient());
    w.setWebChromeClient(new WebChromeClient(){
      @Override public void onShowCustomView(View v,CustomViewCallback c){cv=v;cb=c;setContentView(v);}
      @Override public void onHideCustomView(){setContentView(w);if(cb!=null)cb.onCustomViewHidden();cv=null;}
    });
    w.loadUrl("file:///android_asset/www/index.html");
  }
  @Override public void onBackPressed(){
    if(cv!=null){w.getWebChromeClient().onHideCustomView();}
    else if(w.canGoBack())w.goBack();else super.onBackPressed();
  }
}
