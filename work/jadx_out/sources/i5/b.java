package i5;

import D1.m;
import T4.C;
import T4.t;
import X2.j;
import d5.d;
import d5.i;
import e3.C1733b;
import h5.InterfaceC1806j;
import java.io.EOFException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class b implements InterfaceC1806j {

    /* renamed from: m, reason: collision with root package name */
    public static final t f21865m = t.a("application/json; charset=UTF-8");

    /* renamed from: n, reason: collision with root package name */
    public static final Charset f21866n = Charset.forName("UTF-8");

    /* renamed from: k, reason: collision with root package name */
    public final m f21867k;

    /* renamed from: l, reason: collision with root package name */
    public final j f21868l;

    public b(m mVar, j jVar) {
        this.f21867k = mVar;
        this.f21868l = jVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d5.f, java.lang.Object] */
    @Override // h5.InterfaceC1806j
    public final Object j(Object obj) {
        ?? obj2 = new Object();
        C1733b f6 = this.f21867k.f(new OutputStreamWriter(new d(obj2), f21866n));
        this.f21868l.b(f6, obj);
        f6.close();
        try {
            return new C(f21865m, new i(obj2.D(obj2.f21220l)));
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }
}
