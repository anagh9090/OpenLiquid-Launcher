package a3;

import com.google.gson.reflect.TypeToken;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* renamed from: a3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0165c implements X2.k {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4615k;

    /* renamed from: l, reason: collision with root package name */
    public final P2.e f4616l;

    public /* synthetic */ C0165c(P2.e eVar, int i6) {
        this.f4615k = i6;
        this.f4616l = eVar;
    }

    public static X2.j b(P2.e eVar, D1.m mVar, TypeToken typeToken, Y2.a aVar) {
        X2.j a6;
        Object v5 = eVar.i(TypeToken.get(aVar.value())).v();
        boolean nullSafe = aVar.nullSafe();
        if (v5 instanceof X2.j) {
            a6 = (X2.j) v5;
        } else if (v5 instanceof X2.k) {
            a6 = ((X2.k) v5).a(mVar, typeToken);
        } else {
            throw new IllegalArgumentException("Invalid attempt to bind an instance of " + v5.getClass().getName() + " as a @JsonAdapter for " + typeToken.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
        }
        if (a6 != null && nullSafe) {
            return new X2.b(a6, 2);
        }
        return a6;
    }

    @Override // X2.k
    public final X2.j a(D1.m mVar, TypeToken typeToken) {
        Type[] typeArr;
        X2.j jVar;
        Type type = Object.class;
        P2.e eVar = this.f4616l;
        switch (this.f4615k) {
            case 0:
                Type type2 = typeToken.getType();
                Class rawType = typeToken.getRawType();
                if (!Collection.class.isAssignableFrom(rawType)) {
                    return null;
                }
                if (type2 instanceof WildcardType) {
                    type2 = ((WildcardType) type2).getUpperBounds()[0];
                }
                Z2.d.b(Collection.class.isAssignableFrom(rawType));
                Type h6 = Z2.d.h(type2, rawType, Z2.d.f(type2, rawType, Collection.class), new HashMap());
                if (h6 instanceof ParameterizedType) {
                    type = ((ParameterizedType) h6).getActualTypeArguments()[0];
                }
                return new C0164b(mVar, type, mVar.e(TypeToken.get(type)), eVar.i(typeToken));
            case 1:
                Y2.a aVar = (Y2.a) typeToken.getRawType().getAnnotation(Y2.a.class);
                if (aVar == null) {
                    return null;
                }
                return b(eVar, mVar, typeToken, aVar);
            default:
                Type type3 = typeToken.getType();
                Class rawType2 = typeToken.getRawType();
                if (!Map.class.isAssignableFrom(rawType2)) {
                    return null;
                }
                if (type3 == Properties.class) {
                    typeArr = new Type[]{String.class, String.class};
                } else {
                    if (type3 instanceof WildcardType) {
                        type3 = ((WildcardType) type3).getUpperBounds()[0];
                    }
                    Z2.d.b(Map.class.isAssignableFrom(rawType2));
                    Type h7 = Z2.d.h(type3, rawType2, Z2.d.f(type3, rawType2, Map.class), new HashMap());
                    if (h7 instanceof ParameterizedType) {
                        typeArr = ((ParameterizedType) h7).getActualTypeArguments();
                    } else {
                        typeArr = new Type[]{type, type};
                    }
                }
                Type type4 = typeArr[0];
                if (type4 != Boolean.TYPE && type4 != Boolean.class) {
                    jVar = mVar.e(TypeToken.get(type4));
                } else {
                    jVar = q.f4658c;
                }
                X2.j e = mVar.e(TypeToken.get(typeArr[1]));
                Z2.n i6 = eVar.i(typeToken);
                Type[] typeArr2 = typeArr;
                return new C0167e(this, mVar, typeArr2[0], jVar, typeArr2[1], e, i6);
        }
    }
}
