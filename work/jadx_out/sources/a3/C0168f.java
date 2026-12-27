package a3;

import com.google.gson.reflect.TypeToken;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* renamed from: a3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0168f implements X2.k {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4623k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ X2.j f4624l;

    public /* synthetic */ C0168f(X2.j jVar, int i6) {
        this.f4623k = i6;
        this.f4624l = jVar;
    }

    @Override // X2.k
    public final X2.j a(D1.m mVar, TypeToken typeToken) {
        switch (this.f4623k) {
            case 0:
                if (typeToken.getRawType() == Number.class) {
                    return (C0169g) this.f4624l;
                }
                return null;
            default:
                Class rawType = typeToken.getRawType();
                if (rawType != Calendar.class && rawType != GregorianCalendar.class) {
                    return null;
                }
                return (C0169g) this.f4624l;
        }
    }

    public String toString() {
        switch (this.f4623k) {
            case 1:
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((C0169g) this.f4624l) + "]";
            default:
                return super.toString();
        }
    }
}
