package com.google.android.gms.internal.ads;

import android.os.ConditionVariable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;

/* loaded from: classes.dex */
public final class I4 {

    /* renamed from: c, reason: collision with root package name */
    public static final ConditionVariable f8703c = new ConditionVariable();

    /* renamed from: d, reason: collision with root package name */
    public static volatile Qs f8704d = null;
    public static volatile Random e = null;

    /* renamed from: a, reason: collision with root package name */
    public final X4 f8705a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Boolean f8706b;

    public I4(X4 x42) {
        this.f8705a = x42;
        x42.f10900b.execute(new G4(1, this));
    }

    public final void a(int i6, int i7, long j6, String str, Exception exc) {
        try {
            f8703c.block();
            if (this.f8706b.booleanValue() && f8704d != null) {
                C0459b4 x2 = C0633f4.x();
                String packageName = this.f8705a.f10899a.getPackageName();
                x2.e();
                C0633f4.D((C0633f4) x2.f8546l, packageName);
                x2.e();
                C0633f4.y((C0633f4) x2.f8546l, j6);
                if (str != null) {
                    x2.e();
                    C0633f4.B((C0633f4) x2.f8546l, str);
                }
                if (exc != null) {
                    StringWriter stringWriter = new StringWriter();
                    exc.printStackTrace(new PrintWriter(stringWriter));
                    String stringWriter2 = stringWriter.toString();
                    x2.e();
                    C0633f4.z((C0633f4) x2.f8546l, stringWriter2);
                    String name = exc.getClass().getName();
                    x2.e();
                    C0633f4.A((C0633f4) x2.f8546l, name);
                }
                Qs qs = f8704d;
                byte[] d6 = ((C0633f4) x2.b()).d();
                qs.getClass();
                C1199s1 c1199s1 = new C1199s1(qs, d6);
                c1199s1.f14059b = i6;
                if (i7 != -1) {
                    c1199s1.f14058a = i7;
                }
                c1199s1.d();
            }
        } catch (Exception unused) {
        }
    }
}
