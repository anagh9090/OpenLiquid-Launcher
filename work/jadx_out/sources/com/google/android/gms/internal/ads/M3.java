package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class M3 {

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f9278c = N3.f9418a;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f9279a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public boolean f9280b = false;

    public final synchronized void a(String str, long j6) {
        if (!this.f9280b) {
            this.f9279a.add(new L3(j6, SystemClock.elapsedRealtime(), str));
        } else {
            throw new IllegalStateException("Marker added to finished log");
        }
    }

    public final synchronized void b(String str) {
        long j6;
        this.f9280b = true;
        if (this.f9279a.size() == 0) {
            j6 = 0;
        } else {
            j6 = ((L3) this.f9279a.get(r3.size() - 1)).f9143c - ((L3) this.f9279a.get(0)).f9143c;
        }
        if (j6 > 0) {
            long j7 = ((L3) this.f9279a.get(0)).f9143c;
            N3.b("(%-4d ms) %s", Long.valueOf(j6), str);
            ArrayList arrayList = this.f9279a;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                L3 l32 = (L3) obj;
                long j8 = l32.f9143c;
                N3.b("(+%-4d) [%2d] %s", Long.valueOf(j8 - j7), Long.valueOf(l32.f9142b), l32.f9141a);
                j7 = j8;
            }
        }
    }

    public final void finalize() {
        if (!this.f9280b) {
            b("Request on the loose");
            N3.b("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }
    }
}
