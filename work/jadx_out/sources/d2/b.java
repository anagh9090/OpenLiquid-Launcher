package d2;

import W1.w;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.Up;
import i2.AbstractBinderC1824a;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class b extends AbstractBinderC1824a implements InterfaceC1722a {

    /* renamed from: l, reason: collision with root package name */
    public final Object f21106l;

    public b(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", 0);
        this.f21106l = obj;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.w5, d2.a] */
    public static InterfaceC1722a A2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        if (queryLocalInterface instanceof InterfaceC1722a) {
            return (InterfaceC1722a) queryLocalInterface;
        }
        return new AbstractC1379w5(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 2);
    }

    public static Object U2(InterfaceC1722a interfaceC1722a) {
        if (interfaceC1722a instanceof b) {
            return ((b) interfaceC1722a).f21106l;
        }
        IBinder asBinder = interfaceC1722a.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i6 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i6++;
                field = field2;
            }
        }
        if (i6 == 1) {
            w.e(field);
            if (!field.isAccessible()) {
                field.setAccessible(true);
                try {
                    return field.get(asBinder);
                } catch (IllegalAccessException e) {
                    throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
                } catch (NullPointerException e4) {
                    throw new IllegalArgumentException("Binder object is null.", e4);
                }
            }
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        throw new IllegalArgumentException(Up.j(declaredFields.length, "Unexpected number of IObjectWrapper declared fields: "));
    }
}
