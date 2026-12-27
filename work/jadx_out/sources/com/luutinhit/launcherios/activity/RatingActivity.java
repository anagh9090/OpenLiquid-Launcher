package com.luutinhit.launcherios.activity;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public class RatingActivity extends AppCompatActivity {

    /* renamed from: G, reason: collision with root package name */
    public androidx.appcompat.app.h f19918G;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        com.bumptech.glide.d.N(this.f19918G);
        this.f19918G = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        androidx.appcompat.app.h hVar = this.f19918G;
        if (hVar == null || !hVar.isShowing()) {
            try {
                androidx.appcompat.app.h U5 = com.bumptech.glide.d.U(this, new T(2, this));
                this.f19918G = U5;
                if (U5 == null && !isFinishing() && !isDestroyed()) {
                    finish();
                }
            } catch (Throwable th) {
                th.getMessage();
                if (!isFinishing() && !isDestroyed()) {
                    finish();
                }
            }
        }
    }
}
