package androidx.savedstate;

import I4.d;
import android.os.Bundle;
import androidx.appcompat.app.i;
import androidx.lifecycle.C0206i;
import androidx.lifecycle.EnumC0209l;
import androidx.lifecycle.K;
import androidx.lifecycle.M;
import androidx.lifecycle.N;
import androidx.lifecycle.SavedStateHandleController;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import com.google.android.gms.ads.internal.util.D;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k0.AbstractC1854a;
import v0.InterfaceC2164b;
import v0.InterfaceC2166d;

/* loaded from: classes.dex */
public final class Recreator implements p {

    /* renamed from: k, reason: collision with root package name */
    public final Object f6503k;

    public Recreator(InterfaceC2166d interfaceC2166d) {
        this.f6503k = interfaceC2166d;
    }

    /* JADX WARN: Type inference failed for: r13v3, types: [v0.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [v0.d, androidx.lifecycle.r, java.lang.Object] */
    @Override // androidx.lifecycle.p
    public final void a(r rVar, EnumC0209l enumC0209l) {
        Object obj;
        boolean z5;
        if (enumC0209l == EnumC0209l.ON_CREATE) {
            rVar.u().f(this);
            Bundle c6 = this.f6503k.a().c("androidx.savedstate.Restarter");
            if (c6 != null) {
                ArrayList<String> stringArrayList = c6.getStringArrayList("classes_to_restore");
                if (stringArrayList != null) {
                    int size = stringArrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        String str = stringArrayList.get(i6);
                        i6++;
                        String str2 = str;
                        try {
                            Class<? extends U> asSubclass = Class.forName(str2, false, Recreator.class.getClassLoader()).asSubclass(InterfaceC2164b.class);
                            d.d(asSubclass, "{\n                Class.…class.java)\n            }");
                            try {
                                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object newInstance = declaredConstructor.newInstance(null);
                                    d.d(newInstance, "{\n                constr…wInstance()\n            }");
                                    ?? r22 = this.f6503k;
                                    M t5 = ((N) r22).t();
                                    D a6 = r22.a();
                                    t5.getClass();
                                    Iterator it = new HashSet(t5.f6268a.keySet()).iterator();
                                    while (it.hasNext()) {
                                        String str3 = (String) it.next();
                                        d.e(str3, "key");
                                        K k5 = (K) t5.f6268a.get(str3);
                                        d.b(k5);
                                        t u4 = r22.u();
                                        d.e(a6, "registry");
                                        d.e(u4, "lifecycle");
                                        HashMap hashMap = k5.f6263a;
                                        if (hashMap == null) {
                                            obj = null;
                                        } else {
                                            synchronized (hashMap) {
                                                obj = k5.f6263a.get("androidx.lifecycle.savedstate.vm.tag");
                                            }
                                        }
                                        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
                                        if (savedStateHandleController != null && !(z5 = savedStateHandleController.f6272k)) {
                                            if (z5) {
                                                throw new IllegalStateException("Already attached to lifecycleOwner");
                                            }
                                            savedStateHandleController.f6272k = true;
                                            u4.a(savedStateHandleController);
                                            throw null;
                                        }
                                    }
                                    if (!new HashSet(t5.f6268a.keySet()).isEmpty()) {
                                        if (a6.f6961c) {
                                            i iVar = (i) a6.f6963f;
                                            if (iVar == null) {
                                                iVar = new i(a6);
                                            }
                                            a6.f6963f = iVar;
                                            try {
                                                C0206i.class.getDeclaredConstructor(null);
                                                i iVar2 = (i) a6.f6963f;
                                                if (iVar2 != null) {
                                                    ((LinkedHashSet) iVar2.f4917b).add(C0206i.class.getName());
                                                }
                                            } catch (NoSuchMethodException e) {
                                                throw new IllegalArgumentException("Class " + C0206i.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
                                            }
                                        } else {
                                            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
                                        }
                                    }
                                } catch (Exception e4) {
                                    throw new RuntimeException("Failed to instantiate " + str2, e4);
                                }
                            } catch (NoSuchMethodException e6) {
                                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e6);
                            }
                        } catch (ClassNotFoundException e7) {
                            throw new RuntimeException(AbstractC1854a.o("Class ", str2, " wasn't found"), e7);
                        }
                    }
                    return;
                }
                throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            }
            return;
        }
        throw new AssertionError("Next event must be ON_CREATE");
    }
}
