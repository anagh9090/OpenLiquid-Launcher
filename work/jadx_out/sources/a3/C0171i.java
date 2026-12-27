package a3;

import P4.C0104l;
import c3.AbstractC0230c;
import com.google.gson.reflect.TypeToken;
import e3.C1733b;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import k0.AbstractC1854a;

/* renamed from: a3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0171i {

    /* renamed from: a, reason: collision with root package name */
    public final String f4629a;

    /* renamed from: b, reason: collision with root package name */
    public final Field f4630b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4631c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f4632d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Method f4633f;
    public final /* synthetic */ boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ X2.j f4634h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D1.m f4635i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ TypeToken f4636j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f4637k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f4638l;

    public C0171i(String str, Field field, boolean z5, boolean z6, Method method, boolean z7, X2.j jVar, D1.m mVar, TypeToken typeToken, boolean z8, boolean z9) {
        this.f4633f = method;
        this.g = z7;
        this.f4634h = jVar;
        this.f4635i = mVar;
        this.f4636j = typeToken;
        this.f4637k = z8;
        this.f4638l = z9;
        this.f4629a = str;
        this.f4630b = field;
        this.f4631c = field.getName();
        this.f4632d = z5;
        this.e = z6;
    }

    public final void a(C1733b c1733b, Object obj) {
        Object obj2;
        if (this.f4632d) {
            Field field = this.f4630b;
            Method method = this.f4633f;
            if (method != null) {
                try {
                    obj2 = method.invoke(obj, null);
                } catch (InvocationTargetException e) {
                    throw new C0104l(2, AbstractC1854a.o("Accessor ", AbstractC0230c.d(method, false), " threw exception"), e.getCause());
                }
            } else {
                obj2 = field.get(obj);
            }
            if (obj2 == obj) {
                return;
            }
            c1733b.y(this.f4629a);
            boolean z5 = this.g;
            X2.j jVar = this.f4634h;
            if (!z5) {
                jVar = new m(this.f4635i, jVar, this.f4636j.getType());
            }
            jVar.b(c1733b, obj2);
        }
    }
}
