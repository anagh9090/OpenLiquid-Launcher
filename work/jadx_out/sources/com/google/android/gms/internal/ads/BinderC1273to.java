package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.to, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1273to extends AbstractBinderC1423x5 implements InterfaceC0779ib {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f14343o = 0;

    /* renamed from: k, reason: collision with root package name */
    public final C0264Cd f14344k;

    /* renamed from: l, reason: collision with root package name */
    public final JSONObject f14345l;

    /* renamed from: m, reason: collision with root package name */
    public final long f14346m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f14347n;

    public BinderC1273to(String str, InterfaceC0691gb interfaceC0691gb, C0264Cd c0264Cd, long j6) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
        JSONObject jSONObject = new JSONObject();
        this.f14345l = jSONObject;
        this.f14347n = false;
        this.f14344k = c0264Cd;
        this.f14346m = j6;
        try {
            jSONObject.put("adapter_version", interfaceC0691gb.c().toString());
            jSONObject.put("sdk_version", interfaceC0691gb.h().toString());
            jSONObject.put("name", str);
        } catch (RemoteException | NullPointerException | JSONException unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return false;
                }
                B1.A0 a02 = (B1.A0) AbstractC1467y5.a(parcel, B1.A0.CREATOR);
                AbstractC1467y5.b(parcel);
                synchronized (this) {
                    I3(2, a02.f290l);
                }
            } else {
                String readString = parcel.readString();
                AbstractC1467y5.b(parcel);
                H3(readString);
            }
        } else {
            String readString2 = parcel.readString();
            AbstractC1467y5.b(parcel);
            G3(readString2);
        }
        parcel2.writeNoException();
        return true;
    }

    public final synchronized void G3(String str) {
        if (this.f14347n) {
            return;
        }
        if (str == null) {
            H3("Adapter returned null signals");
            return;
        }
        try {
            this.f14345l.put("signals", str);
            C1161r7 c1161r7 = AbstractC1293u7.f14660r1;
            B1.r rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                JSONObject jSONObject = this.f14345l;
                A1.r.f67A.f75j.getClass();
                jSONObject.put("latency", SystemClock.elapsedRealtime() - this.f14346m);
            }
            if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14654q1)).booleanValue()) {
                this.f14345l.put("signal_error_code", 0);
            }
        } catch (JSONException unused) {
        }
        this.f14344k.b(this.f14345l);
        this.f14347n = true;
    }

    public final synchronized void H3(String str) {
        I3(2, str);
    }

    public final synchronized void I3(int i6, String str) {
        try {
            if (this.f14347n) {
                return;
            }
            try {
                this.f14345l.put("signal_error", str);
                C1161r7 c1161r7 = AbstractC1293u7.f14660r1;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    JSONObject jSONObject = this.f14345l;
                    A1.r.f67A.f75j.getClass();
                    jSONObject.put("latency", SystemClock.elapsedRealtime() - this.f14346m);
                }
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14654q1)).booleanValue()) {
                    this.f14345l.put("signal_error_code", i6);
                }
            } catch (JSONException unused) {
            }
            this.f14344k.b(this.f14345l);
            this.f14347n = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void j() {
        if (this.f14347n) {
            return;
        }
        try {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14654q1)).booleanValue()) {
                this.f14345l.put("signal_error_code", 0);
            }
        } catch (JSONException unused) {
        }
        this.f14344k.b(this.f14345l);
        this.f14347n = true;
    }
}
