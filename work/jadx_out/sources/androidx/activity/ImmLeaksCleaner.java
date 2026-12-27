package androidx.activity;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.EnumC0209l;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import java.lang.reflect.Field;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class ImmLeaksCleaner implements p {

    /* renamed from: l, reason: collision with root package name */
    public static int f4794l;

    /* renamed from: m, reason: collision with root package name */
    public static Field f4795m;

    /* renamed from: n, reason: collision with root package name */
    public static Field f4796n;

    /* renamed from: o, reason: collision with root package name */
    public static Field f4797o;

    /* renamed from: k, reason: collision with root package name */
    public ComponentActivity f4798k;

    @Override // androidx.lifecycle.p
    public final void a(r rVar, EnumC0209l enumC0209l) {
        if (enumC0209l == EnumC0209l.ON_DESTROY) {
            if (f4794l == 0) {
                try {
                    f4794l = 2;
                    Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                    f4796n = declaredField;
                    declaredField.setAccessible(true);
                    Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                    f4797o = declaredField2;
                    declaredField2.setAccessible(true);
                    Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                    f4795m = declaredField3;
                    declaredField3.setAccessible(true);
                    f4794l = 1;
                } catch (NoSuchFieldException unused) {
                }
            }
            if (f4794l == 1) {
                InputMethodManager inputMethodManager = (InputMethodManager) this.f4798k.getSystemService("input_method");
                try {
                    Object obj = f4795m.get(inputMethodManager);
                    if (obj != null) {
                        synchronized (obj) {
                            try {
                                View view = (View) f4796n.get(inputMethodManager);
                                if (view != null) {
                                    if (!view.isAttachedToWindow()) {
                                        f4797o.set(inputMethodManager, null);
                                        inputMethodManager.isActive();
                                    }
                                }
                            } catch (IllegalAccessException unused2) {
                            } catch (ClassCastException unused3) {
                            } catch (IllegalAccessException unused4) {
                            } finally {
                            }
                        }
                    }
                } catch (IllegalAccessException unused5) {
                }
            }
        }
    }
}
