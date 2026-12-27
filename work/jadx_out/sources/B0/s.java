package B0;

import O.S;
import android.view.ViewGroup;
import com.google.android.renderscript.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import r.C2039e;
import r.C2044j;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final C0000a f275a;

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f276b;

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f277c;

    /* JADX WARN: Type inference failed for: r0v0, types: [B0.o, B0.a] */
    static {
        ?? oVar = new o();
        oVar.f212G = new ArrayList();
        oVar.f213H = true;
        oVar.f215J = false;
        oVar.f216K = 0;
        oVar.f213H = false;
        oVar.K(new j(2));
        oVar.K(new o());
        oVar.K(new j(1));
        f275a = oVar;
        f276b = new ThreadLocal();
        f277c = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.ViewTreeObserver$OnPreDrawListener, java.lang.Object, android.view.View$OnAttachStateChangeListener, B0.r] */
    public static void a(ViewGroup viewGroup, o oVar) {
        ArrayList arrayList = f277c;
        if (!arrayList.contains(viewGroup)) {
            WeakHashMap weakHashMap = S.f2213a;
            if (viewGroup.isLaidOut()) {
                arrayList.add(viewGroup);
                if (oVar == null) {
                    oVar = f275a;
                }
                o clone = oVar.clone();
                ArrayList arrayList2 = (ArrayList) b().get(viewGroup);
                if (arrayList2 != null && arrayList2.size() > 0) {
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        ((o) obj).y(viewGroup);
                    }
                }
                if (clone != null) {
                    clone.i(viewGroup, true);
                }
                if (viewGroup.getTag(R.id.transition_current_scene) == null) {
                    viewGroup.setTag(R.id.transition_current_scene, null);
                    if (clone != null) {
                        ?? obj2 = new Object();
                        obj2.f273k = clone;
                        obj2.f274l = viewGroup;
                        viewGroup.addOnAttachStateChangeListener(obj2);
                        viewGroup.getViewTreeObserver().addOnPreDrawListener(obj2);
                        return;
                    }
                    return;
                }
                throw new ClassCastException();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [r.e, java.lang.Object, r.j] */
    public static C2039e b() {
        C2039e c2039e;
        ThreadLocal threadLocal = f276b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (c2039e = (C2039e) weakReference.get()) != null) {
            return c2039e;
        }
        ?? c2044j = new C2044j(0);
        threadLocal.set(new WeakReference(c2044j));
        return c2044j;
    }
}
