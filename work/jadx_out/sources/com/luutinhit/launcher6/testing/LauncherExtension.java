package com.luutinhit.launcher6.testing;

import android.os.Bundle;
import com.luutinhit.launcher6.Launcher;
import g2.g;

/* loaded from: classes.dex */
public class LauncherExtension extends Launcher {
    @Override // com.luutinhit.launcher6.Launcher, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setLauncherCallbacks(new g(this));
        super.onCreate(bundle);
    }
}
