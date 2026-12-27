package n0;

import O.n0;
import P4.C0096d;
import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import n.ExecutorC1965a;
import v4.f;
import y4.InterfaceC2257c;
import z4.EnumC2273a;

/* renamed from: n0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1969b {

    /* renamed from: a, reason: collision with root package name */
    public final MeasurementManager f23115a;

    public C1969b(Context context) {
        Object systemService;
        systemService = context.getSystemService((Class<Object>) n0.m());
        I4.d.d(systemService, "context.getSystemService…:class.java\n            )");
        this.f23115a = n0.d(systemService);
    }

    public Object a(AbstractC1968a abstractC1968a, InterfaceC2257c<? super f> interfaceC2257c) {
        new C0096d(com.bumptech.glide.d.D(interfaceC2257c)).m();
        n0.o();
        throw null;
    }

    public Object b(InterfaceC2257c<? super Integer> interfaceC2257c) {
        C0096d c0096d = new C0096d(com.bumptech.glide.d.D(interfaceC2257c));
        c0096d.m();
        this.f23115a.getMeasurementApiStatus(new ExecutorC1965a(1), new K.d(c0096d));
        Object l2 = c0096d.l();
        EnumC2273a enumC2273a = EnumC2273a.f25177k;
        return l2;
    }

    public Object c(Uri uri, InputEvent inputEvent, InterfaceC2257c<? super f> interfaceC2257c) {
        C0096d c0096d = new C0096d(com.bumptech.glide.d.D(interfaceC2257c));
        c0096d.m();
        this.f23115a.registerSource(uri, inputEvent, new ExecutorC1965a(1), new K.d(c0096d));
        Object l2 = c0096d.l();
        if (l2 == EnumC2273a.f25177k) {
            return l2;
        }
        return f.f24398b;
    }

    public Object d(Uri uri, InterfaceC2257c<? super f> interfaceC2257c) {
        C0096d c0096d = new C0096d(com.bumptech.glide.d.D(interfaceC2257c));
        c0096d.m();
        this.f23115a.registerTrigger(uri, new ExecutorC1965a(1), new K.d(c0096d));
        Object l2 = c0096d.l();
        if (l2 == EnumC2273a.f25177k) {
            return l2;
        }
        return f.f24398b;
    }

    public Object e(AbstractC1970c abstractC1970c, InterfaceC2257c<? super f> interfaceC2257c) {
        new C0096d(com.bumptech.glide.d.D(interfaceC2257c)).m();
        n0.w();
        throw null;
    }

    public Object f(d dVar, InterfaceC2257c<? super f> interfaceC2257c) {
        new C0096d(com.bumptech.glide.d.D(interfaceC2257c)).m();
        n0.x();
        throw null;
    }
}
