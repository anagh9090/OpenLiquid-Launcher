package com.luutinhit.launcher6.testing;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.f3;

/* loaded from: classes.dex */
public class ToggleWeightWatcher extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        View view;
        super.onCreate(bundle);
        Rect rect = f3.f18250a;
        int i6 = 0;
        SharedPreferences sharedPreferences = getSharedPreferences("com.luutinhit.launcher6.prefs", 0);
        boolean z5 = sharedPreferences.getBoolean("debug.show_mem", true);
        sharedPreferences.edit().putBoolean("debug.show_mem", true ^ z5).apply();
        Launcher launcher = (Launcher) T1.b().f17365a.m();
        if (launcher != null && (view = launcher.mWeightWatcher) != null) {
            if (z5) {
                i6 = 8;
            }
            view.setVisibility(i6);
        }
        finish();
    }
}
