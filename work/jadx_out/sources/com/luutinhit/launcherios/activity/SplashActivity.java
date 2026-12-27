package com.luutinhit.launcherios.activity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public class SplashActivity extends BaseActivity {

    /* renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ int f19921M = 0;

    /* renamed from: K, reason: collision with root package name */
    public final Handler f19922K = new Handler(Looper.getMainLooper());

    /* renamed from: L, reason: collision with root package name */
    public T f19923L;

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        T t5 = new T(3, this);
        this.f19923L = t5;
        this.f19922K.postDelayed(t5, 3000L);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        T t5;
        Handler handler = this.f19922K;
        if (handler != null && (t5 = this.f19923L) != null) {
            handler.removeCallbacks(t5);
        }
        super.onDestroy();
    }
}
