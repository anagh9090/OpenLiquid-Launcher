package i5;

import A1.p;
import D1.m;
import com.google.gson.reflect.TypeToken;
import h5.AbstractC1805i;
import h5.InterfaceC1806j;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import m2.h;

/* loaded from: classes.dex */
public final class a extends AbstractC1805i {

    /* renamed from: a, reason: collision with root package name */
    public final m f21864a;

    public a(m mVar) {
        this.f21864a = mVar;
    }

    @Override // h5.AbstractC1805i
    public final InterfaceC1806j a(Type type) {
        TypeToken<?> typeToken = TypeToken.get(type);
        m mVar = this.f21864a;
        return new b(mVar, mVar.e(typeToken));
    }

    @Override // h5.AbstractC1805i
    public final InterfaceC1806j b(Type type, Annotation[] annotationArr, p pVar) {
        TypeToken<?> typeToken = TypeToken.get(type);
        m mVar = this.f21864a;
        return new h(mVar, mVar.e(typeToken), 25, false);
    }
}
