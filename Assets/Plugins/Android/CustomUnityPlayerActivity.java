package com.unity3d.player;

import android.content.Intent;
import android.util.Log;


/**
 * Custom activity to ensure Unity gets updated intent extras.
 */
public class CustomUnityPlayerActivity extends UnityPlayerActivity {

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent); // Allows Unity to access the updated intent
    }
    
    @Override
    public void onBackPressed() {
        Log.d("CustomUnityPlayerActivity", "Back pressed - finishing activity");
        finish();  // Close Unity activity and return to Android app
    }
}
