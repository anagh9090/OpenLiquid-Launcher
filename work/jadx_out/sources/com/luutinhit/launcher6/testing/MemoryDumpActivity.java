package com.luutinhit.launcher6.testing;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.ads.internal.util.G;
import v3.ServiceConnectionC2171a;

/* loaded from: classes.dex */
public class MemoryDumpActivity extends Activity {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f19144k = 0;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        bindService(new Intent(this, (Class<?>) MemoryTracker.class), new ServiceConnectionC2171a(this, new G(16, this)), 1);
    }
}
