package com.xurl;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;

public class ShareActivity extends Activity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        Intent intent = getIntent();
        String action = intent.getAction();
        String type = intent.getType();
        
        if (Intent.ACTION_SEND.equals(action) && type != null && "text/plain".equals(type)) {
            String sharedText = intent.getStringExtra(Intent.EXTRA_TEXT);
            
            if (sharedText != null && isUrl(sharedText)) {
                String cleanedUrl = cleanUrl(sharedText);
                
                // Copy to clipboard
                ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("URL", cleanedUrl);
                clipboard.setPrimaryClip(clip);
                
                // Share the cleaned URL
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, cleanedUrl);
                startActivity(Intent.createChooser(shareIntent, null));
            }
        }
        
        finish();
    }
    
    private boolean isUrl(String text) {
        return Patterns.WEB_URL.matcher(text.trim()).matches();
    }
    
    private String cleanUrl(String url) {
        int questionMarkIndex = url.indexOf('?');
        if (questionMarkIndex != -1) {
            return url.substring(0, questionMarkIndex);
        }
        return url;
    }
}
