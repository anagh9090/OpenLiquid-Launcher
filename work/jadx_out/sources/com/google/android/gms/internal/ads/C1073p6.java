package com.google.android.gms.internal.ads;

import android.os.Environment;
import android.os.SystemClock;
import android.util.Base64;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.p6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1073p6 {

    /* renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.manager.w f13513a;

    /* renamed from: b, reason: collision with root package name */
    public final C0854k7 f13514b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f13515c;

    public C1073p6() {
        this.f13514b = C0898l7.I();
        this.f13515c = false;
        this.f13513a = new com.bumptech.glide.manager.w(4);
    }

    public final synchronized void a(InterfaceC1029o6 interfaceC1029o6) {
        if (this.f13515c) {
            try {
                interfaceC1029o6.h(this.f13514b);
            } catch (NullPointerException e) {
                A1.r.f67A.g.i("AdMobClearcutLogger.modify", e);
            }
        }
    }

    public final synchronized void b(int i6) {
        if (!this.f13515c) {
            return;
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.u4)).booleanValue()) {
            d(i6);
        } else {
            e(i6);
        }
    }

    public final synchronized String c(int i6) {
        StringBuilder sb;
        String D5 = ((C0898l7) this.f13514b.f8546l).D();
        A1.r.f67A.f75j.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String encodeToString = Base64.encodeToString(((C0898l7) this.f13514b.b()).d(), 3);
        sb = new StringBuilder("id=");
        sb.append(D5);
        sb.append(",timestamp=");
        sb.append(elapsedRealtime);
        sb.append(",event=");
        sb.append(i6 - 1);
        sb.append(",data=");
        sb.append(encodeToString);
        sb.append("\n");
        return sb.toString();
    }

    public final synchronized void d(int i6) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return;
        }
        int i7 = Us.f10477a;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(new File(externalStorageDirectory, "clearcut_events.txt").getPath()), true);
            try {
                try {
                    fileOutputStream.write(c(i6).getBytes());
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                        com.google.android.gms.ads.internal.util.E.k("Could not close Clearcut output stream.");
                    }
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused2) {
                        com.google.android.gms.ads.internal.util.E.k("Could not close Clearcut output stream.");
                    }
                    throw th;
                }
            } catch (IOException unused3) {
                com.google.android.gms.ads.internal.util.E.k("Could not write Clearcut to file.");
                try {
                    fileOutputStream.close();
                } catch (IOException unused4) {
                    com.google.android.gms.ads.internal.util.E.k("Could not close Clearcut output stream.");
                }
            }
        } catch (FileNotFoundException unused5) {
            com.google.android.gms.ads.internal.util.E.k("Could not find file for Clearcut");
        }
    }

    public final synchronized void e(int i6) {
        C0854k7 c0854k7 = this.f13514b;
        c0854k7.e();
        C0898l7.z((C0898l7) c0854k7.f8546l);
        ArrayList x2 = com.google.android.gms.ads.internal.util.J.x();
        c0854k7.e();
        C0898l7.y((C0898l7) c0854k7.f8546l, x2);
        O3 o32 = new O3(this.f13513a, ((C0898l7) this.f13514b.b()).d());
        int i7 = i6 - 1;
        o32.f9554l = i7;
        o32.o();
        com.google.android.gms.ads.internal.util.E.k("Logging Event with event code : ".concat(String.valueOf(Integer.toString(i7, 10))));
    }

    public C1073p6(com.bumptech.glide.manager.w wVar) {
        this.f13514b = C0898l7.I();
        this.f13513a = wVar;
        this.f13515c = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14674t4)).booleanValue();
    }
}
