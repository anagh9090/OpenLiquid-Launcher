package a3;

import com.google.gson.reflect.TypeToken;
import d3.C1723a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;

/* renamed from: a3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0163a implements X2.k {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4610k;

    public /* synthetic */ C0163a(int i6) {
        this.f4610k = i6;
    }

    @Override // X2.k
    public final X2.j a(D1.m mVar, TypeToken typeToken) {
        Type componentType;
        switch (this.f4610k) {
            case 0:
                Type type = typeToken.getType();
                boolean z5 = type instanceof GenericArrayType;
                if (!z5 && (!(type instanceof Class) || !((Class) type).isArray())) {
                    return null;
                }
                if (z5) {
                    componentType = ((GenericArrayType) type).getGenericComponentType();
                } else {
                    componentType = ((Class) type).getComponentType();
                }
                return new C0164b(mVar, mVar.e(TypeToken.get(componentType)), Z2.d.g(componentType));
            case 1:
                if (typeToken.getRawType() == Date.class) {
                    return new C0166d();
                }
                return null;
            case 2:
                if (typeToken.getRawType() == Object.class) {
                    return new C0170h(mVar);
                }
                return null;
            case 3:
                Class rawType = typeToken.getRawType();
                if (Enum.class.isAssignableFrom(rawType) && rawType != Enum.class) {
                    if (!rawType.isEnum()) {
                        rawType = rawType.getSuperclass();
                    }
                    return new m(rawType);
                }
                return null;
            case 4:
                if (typeToken.getRawType() == java.sql.Date.class) {
                    return new C1723a(0);
                }
                return null;
            case 5:
                if (typeToken.getRawType() == Time.class) {
                    return new C1723a(1);
                }
                return null;
            default:
                if (typeToken.getRawType() == Timestamp.class) {
                    mVar.getClass();
                    return new C1723a(mVar.e(TypeToken.get(Date.class)));
                }
                return null;
        }
    }
}
