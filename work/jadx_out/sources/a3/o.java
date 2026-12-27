package a3;

import com.google.gson.reflect.TypeToken;

/* loaded from: classes.dex */
public final class o implements X2.k {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Class f4651k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Class f4652l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ X2.j f4653m;

    public o(Class cls, Class cls2, X2.j jVar) {
        this.f4651k = cls;
        this.f4652l = cls2;
        this.f4653m = jVar;
    }

    @Override // X2.k
    public final X2.j a(D1.m mVar, TypeToken typeToken) {
        Class rawType = typeToken.getRawType();
        if (rawType != this.f4651k && rawType != this.f4652l) {
            return null;
        }
        return this.f4653m;
    }

    public final String toString() {
        return "Factory[type=" + this.f4652l.getName() + "+" + this.f4651k.getName() + ",adapter=" + this.f4653m + "]";
    }
}
