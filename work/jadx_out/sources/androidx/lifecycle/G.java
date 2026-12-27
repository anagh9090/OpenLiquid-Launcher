package androidx.lifecycle;

import android.content.Context;
import android.os.Build;
import androidx.activity.ComponentActivity;
import d0.C1699b;
import d0.C1700c;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import x0.C2224d;
import x0.C2227g;
import x0.C2228h;

/* loaded from: classes.dex */
public final class G extends I4.e implements H4.a {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f6253l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f6254m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(int i6, Object obj) {
        super(0);
        this.f6253l = i6;
        this.f6254m = obj;
    }

    @Override // H4.a
    public final Object a() {
        C2227g c2227g;
        switch (this.f6253l) {
            case 0:
                ComponentActivity componentActivity = (ComponentActivity) this.f6254m;
                ArrayList arrayList = new ArrayList();
                I4.h.f1742a.getClass();
                Class a6 = new I4.b(I.class).a();
                I4.d.c(a6, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
                arrayList.add(new C1700c(a6));
                C1700c[] c1700cArr = (C1700c[]) arrayList.toArray(new C1700c[0]);
                C1700c[] c1700cArr2 = (C1700c[]) Arrays.copyOf(c1700cArr, c1700cArr.length);
                I4.d.e(c1700cArr2, "initializers");
                M t5 = componentActivity.t();
                D.u s4 = componentActivity.s();
                I4.d.e(t5, "store");
                I4.d.e(s4, "defaultCreationExtras");
                LinkedHashMap linkedHashMap = t5.f6268a;
                K k5 = (K) linkedHashMap.get("androidx.lifecycle.internal.SavedStateHandlesVM");
                if (I.class.isInstance(k5)) {
                    I4.d.c(k5, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
                } else {
                    ((LinkedHashMap) new C1699b(s4).f811k).put(L.f6266b, "androidx.lifecycle.internal.SavedStateHandlesVM");
                    try {
                        k5 = null;
                        for (C1700c c1700c : c1700cArr2) {
                            if (c1700c.f21041a.equals(I.class)) {
                                k5 = new I();
                            }
                        }
                        if (k5 != null) {
                            K k6 = (K) linkedHashMap.put("androidx.lifecycle.internal.SavedStateHandlesVM", k5);
                            if (k6 != null) {
                                k6.a();
                            }
                        } else {
                            throw new IllegalArgumentException("No initializer set for given class ".concat(I.class.getName()));
                        }
                    } catch (AbstractMethodError unused) {
                        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
                    }
                }
                return (I) k5;
            case 1:
                s0.p pVar = (s0.p) this.f6254m;
                String b2 = pVar.b();
                s0.m mVar = pVar.f23972a;
                mVar.getClass();
                mVar.a();
                mVar.b();
                return mVar.g().v().g(b2);
            default:
                int i6 = Build.VERSION.SDK_INT;
                C2228h c2228h = (C2228h) this.f6254m;
                if (i6 >= 23 && c2228h.f25011l != null && c2228h.f25013n) {
                    Context context = c2228h.f25010k;
                    I4.d.e(context, "context");
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    I4.d.d(noBackupFilesDir, "context.noBackupFilesDir");
                    c2227g = new C2227g(context, new File(noBackupFilesDir, c2228h.f25011l).getAbsolutePath(), new C2224d(), c2228h.f25012m);
                } else {
                    c2227g = new C2227g(c2228h.f25010k, c2228h.f25011l, new C2224d(), c2228h.f25012m);
                }
                c2227g.setWriteAheadLoggingEnabled(c2228h.f25015p);
                return c2227g;
        }
    }
}
