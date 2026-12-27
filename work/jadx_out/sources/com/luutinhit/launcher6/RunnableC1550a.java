package com.luutinhit.launcher6;

import android.os.Handler;

/* renamed from: com.luutinhit.launcher6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1550a implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public long f17543k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f17544l;

    /* renamed from: n, reason: collision with root package name */
    public I2 f17546n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f17547o = false;

    /* renamed from: m, reason: collision with root package name */
    public final Handler f17545m = new Handler();

    public final void a() {
        this.f17543k = 0L;
        this.f17547o = false;
    }

    public final void b(long j6) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f17547o = true;
        long j7 = j6 + currentTimeMillis;
        this.f17543k = j7;
        if (!this.f17544l) {
            this.f17545m.postDelayed(this, j7 - currentTimeMillis);
            this.f17544l = true;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17544l = false;
        if (this.f17543k != 0) {
            long currentTimeMillis = System.currentTimeMillis();
            long j6 = this.f17543k;
            if (j6 > currentTimeMillis) {
                this.f17545m.postDelayed(this, Math.max(0L, j6 - currentTimeMillis));
                this.f17544l = true;
                return;
            }
            this.f17547o = false;
            I2 i22 = this.f17546n;
            if (i22 != null) {
                i22.j(this);
            }
        }
    }
}
