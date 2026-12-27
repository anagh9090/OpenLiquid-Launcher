package androidx.activity;

import D.u;
import T1.j;
import Z0.l;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.support.v4.media.session.i;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.x;
import androidx.lifecycle.C;
import androidx.lifecycle.E;
import androidx.lifecycle.EnumC0209l;
import androidx.lifecycle.EnumC0210m;
import androidx.lifecycle.F;
import androidx.lifecycle.H;
import androidx.lifecycle.InterfaceC0205h;
import androidx.lifecycle.L;
import androidx.lifecycle.M;
import androidx.lifecycle.N;
import androidx.lifecycle.SavedStateHandleAttacher;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import com.bumptech.glide.manager.w;
import com.google.android.gms.ads.internal.util.D;
import com.google.android.renderscript.R;
import d.InterfaceC1697a;
import d0.C1698a;
import d0.C1699b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import k0.AbstractC1854a;
import m2.h;
import o.C1975b;
import o.C1979f;
import v0.InterfaceC2165c;
import v0.InterfaceC2166d;

/* loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements N, InterfaceC0205h, InterfaceC2166d {

    /* renamed from: z */
    public static final /* synthetic */ int f4776z = 0;

    /* renamed from: l */
    public final l f4777l;

    /* renamed from: m */
    public final h f4778m;

    /* renamed from: n */
    public final t f4779n;

    /* renamed from: o */
    public final w f4780o;

    /* renamed from: p */
    public M f4781p;

    /* renamed from: q */
    public final g f4782q;

    /* renamed from: r */
    public final int f4783r;

    /* renamed from: s */
    public final AtomicInteger f4784s;

    /* renamed from: t */
    public final d f4785t;

    /* renamed from: u */
    public final CopyOnWriteArrayList f4786u;

    /* renamed from: v */
    public final CopyOnWriteArrayList f4787v;

    /* renamed from: w */
    public final CopyOnWriteArrayList f4788w;

    /* renamed from: x */
    public final CopyOnWriteArrayList f4789x;

    /* renamed from: y */
    public final CopyOnWriteArrayList f4790y;

    /* renamed from: androidx.activity.ComponentActivity$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 implements p {
        public AnonymousClass3() {
        }

        @Override // androidx.lifecycle.p
        public final void a(r rVar, EnumC0209l enumC0209l) {
            View view;
            if (enumC0209l == EnumC0209l.ON_STOP) {
                Window window = ComponentActivity.this.getWindow();
                if (window != null) {
                    view = window.peekDecorView();
                } else {
                    view = null;
                }
                if (view != null) {
                    view.cancelPendingInputEvents();
                }
            }
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$4 */
    /* loaded from: classes.dex */
    public class AnonymousClass4 implements p {
        public AnonymousClass4() {
        }

        @Override // androidx.lifecycle.p
        public final void a(r rVar, EnumC0209l enumC0209l) {
            if (enumC0209l == EnumC0209l.ON_DESTROY) {
                ComponentActivity.this.f4777l.f4263k = null;
                if (!ComponentActivity.this.isChangingConfigurations()) {
                    ComponentActivity.this.t().a();
                }
            }
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$5 */
    /* loaded from: classes.dex */
    public class AnonymousClass5 implements p {
        public AnonymousClass5() {
        }

        @Override // androidx.lifecycle.p
        public final void a(r rVar, EnumC0209l enumC0209l) {
            ComponentActivity componentActivity = ComponentActivity.this;
            if (componentActivity.f4781p == null) {
                e eVar = (e) componentActivity.getLastNonConfigurationInstance();
                if (eVar != null) {
                    componentActivity.f4781p = eVar.f4806a;
                }
                if (componentActivity.f4781p == null) {
                    componentActivity.f4781p = new M();
                }
            }
            componentActivity.f4779n.f(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [androidx.activity.ImmLeaksCleaner, androidx.lifecycle.q, java.lang.Object] */
    public ComponentActivity() {
        InterfaceC2165c interfaceC2165c;
        this.f4777l = new l();
        this.f4778m = new h((Runnable) new B3.l(4, this));
        t tVar = new t(this);
        this.f4779n = tVar;
        w wVar = new w(this);
        this.f4780o = wVar;
        this.f4782q = new g(new A3.h(21, this));
        this.f4784s = new AtomicInteger();
        this.f4785t = new d(this);
        this.f4786u = new CopyOnWriteArrayList();
        this.f4787v = new CopyOnWriteArrayList();
        this.f4788w = new CopyOnWriteArrayList();
        this.f4789x = new CopyOnWriteArrayList();
        this.f4790y = new CopyOnWriteArrayList();
        tVar.a(new p() { // from class: androidx.activity.ComponentActivity.3
            public AnonymousClass3() {
            }

            @Override // androidx.lifecycle.p
            public final void a(r rVar, EnumC0209l enumC0209l) {
                View view;
                if (enumC0209l == EnumC0209l.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    if (window != null) {
                        view = window.peekDecorView();
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        view.cancelPendingInputEvents();
                    }
                }
            }
        });
        tVar.a(new p() { // from class: androidx.activity.ComponentActivity.4
            public AnonymousClass4() {
            }

            @Override // androidx.lifecycle.p
            public final void a(r rVar, EnumC0209l enumC0209l) {
                if (enumC0209l == EnumC0209l.ON_DESTROY) {
                    ComponentActivity.this.f4777l.f4263k = null;
                    if (!ComponentActivity.this.isChangingConfigurations()) {
                        ComponentActivity.this.t().a();
                    }
                }
            }
        });
        tVar.a(new p() { // from class: androidx.activity.ComponentActivity.5
            public AnonymousClass5() {
            }

            @Override // androidx.lifecycle.p
            public final void a(r rVar, EnumC0209l enumC0209l) {
                ComponentActivity componentActivity = ComponentActivity.this;
                if (componentActivity.f4781p == null) {
                    e eVar = (e) componentActivity.getLastNonConfigurationInstance();
                    if (eVar != null) {
                        componentActivity.f4781p = eVar.f4806a;
                    }
                    if (componentActivity.f4781p == null) {
                        componentActivity.f4781p = new M();
                    }
                }
                componentActivity.f4779n.f(this);
            }
        });
        wVar.c();
        EnumC0210m enumC0210m = tVar.f6293c;
        if (enumC0210m != EnumC0210m.f6283l && enumC0210m != EnumC0210m.f6284m) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        D d6 = (D) wVar.f6886l;
        d6.getClass();
        Iterator it = ((C1979f) d6.f6962d).iterator();
        while (true) {
            C1975b c1975b = (C1975b) it;
            if (!c1975b.hasNext()) {
                interfaceC2165c = null;
                break;
            }
            Map.Entry entry = (Map.Entry) c1975b.next();
            I4.d.d(entry, "components");
            String str = (String) entry.getKey();
            interfaceC2165c = (InterfaceC2165c) entry.getValue();
            if (I4.d.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                break;
            }
        }
        if (interfaceC2165c == null) {
            H h6 = new H((D) this.f4780o.f6886l, this);
            ((D) this.f4780o.f6886l).e("androidx.lifecycle.internal.SavedStateHandlesProvider", h6);
            this.f4779n.a(new SavedStateHandleAttacher(h6));
        }
        if (Build.VERSION.SDK_INT <= 23) {
            t tVar2 = this.f4779n;
            ?? obj = new Object();
            obj.f4798k = this;
            tVar2.a(obj);
        }
        ((D) this.f4780o.f6886l).e("android:support:activity-result", new InterfaceC2165c() { // from class: androidx.activity.b
            @Override // v0.InterfaceC2165c
            public final Bundle a() {
                int i6 = ComponentActivity.f4776z;
                ComponentActivity componentActivity = ComponentActivity.this;
                Bundle bundle = new Bundle();
                d dVar = componentActivity.f4785t;
                dVar.getClass();
                HashMap hashMap = dVar.f4827c;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(dVar.e));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) dVar.f4830h.clone());
                bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", dVar.f4825a);
                return bundle;
            }
        });
        y(new InterfaceC1697a() { // from class: androidx.activity.c
            @Override // d.InterfaceC1697a
            public final void a() {
                ComponentActivity componentActivity = ComponentActivity.this;
                Bundle c6 = ((D) componentActivity.f4780o.f6886l).c("android:support:activity-result");
                if (c6 != null) {
                    d dVar = componentActivity.f4785t;
                    dVar.getClass();
                    ArrayList<Integer> integerArrayList = c6.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c6.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        dVar.e = c6.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        dVar.f4825a = (Random) c6.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
                        Bundle bundle = c6.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        Bundle bundle2 = dVar.f4830h;
                        bundle2.putAll(bundle);
                        for (int i6 = 0; i6 < stringArrayList.size(); i6++) {
                            String str2 = stringArrayList.get(i6);
                            HashMap hashMap = dVar.f4827c;
                            boolean containsKey = hashMap.containsKey(str2);
                            HashMap hashMap2 = dVar.f4826b;
                            if (containsKey) {
                                Integer num = (Integer) hashMap.remove(str2);
                                if (!bundle2.containsKey(str2)) {
                                    hashMap2.remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i6);
                            num2.intValue();
                            String str3 = stringArrayList.get(i6);
                            hashMap2.put(num2, str3);
                            hashMap.put(str3, num2);
                        }
                    }
                }
            }
        });
    }

    public final androidx.activity.result.c A(x xVar, androidx.activity.result.b bVar) {
        return this.f4785t.c("activity_rq#" + this.f4784s.getAndIncrement(), this, xVar, bVar);
    }

    @Override // v0.InterfaceC2166d
    public final D a() {
        return (D) this.f4780o.f6886l;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        z();
        super.addContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i6, int i7, Intent intent) {
        if (!this.f4785t.a(i6, i7, intent)) {
            super.onActivityResult(i6, i7, intent);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.f4782q.b();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.f4786u.iterator();
        while (it.hasNext()) {
            ((L.f) it.next()).a(configuration);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f4780o.d(bundle);
        l lVar = this.f4777l;
        lVar.f4263k = this;
        Iterator it = ((CopyOnWriteArraySet) lVar.f4264l).iterator();
        while (it.hasNext()) {
            ((InterfaceC1697a) it.next()).a();
        }
        super.onCreate(bundle);
        int i6 = E.f6248l;
        C.b(this);
        int i7 = this.f4783r;
        if (i7 != 0) {
            setContentView(i7);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i6, Menu menu) {
        if (i6 == 0) {
            super.onCreatePanelMenu(i6, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.f4778m.f22688m).iterator();
            if (it.hasNext()) {
                throw AbstractC1854a.m(it);
            }
            return true;
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        if (super.onMenuItemSelected(i6, menuItem)) {
            return true;
        }
        if (i6 == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.f4778m.f22688m).iterator();
            if (it.hasNext()) {
                throw AbstractC1854a.m(it);
            }
            return false;
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z5) {
        Iterator it = this.f4789x.iterator();
        while (it.hasNext()) {
            ((L.f) it.next()).a(new j(1));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.f4788w.iterator();
        while (it.hasNext()) {
            ((L.f) it.next()).a(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i6, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.f4778m.f22688m).iterator();
        if (!it.hasNext()) {
            super.onPanelClosed(i6, menu);
            return;
        }
        throw AbstractC1854a.m(it);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z5) {
        Iterator it = this.f4790y.iterator();
        while (it.hasNext()) {
            ((L.f) it.next()).a(new P2.e(2));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i6, View view, Menu menu) {
        if (i6 == 0) {
            super.onPreparePanel(i6, view, menu);
            Iterator it = ((CopyOnWriteArrayList) this.f4778m.f22688m).iterator();
            if (it.hasNext()) {
                throw AbstractC1854a.m(it);
            }
            return true;
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        if (!this.f4785t.a(i6, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) && Build.VERSION.SDK_INT >= 23) {
            super.onRequestPermissionsResult(i6, strArr, iArr);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, androidx.activity.e] */
    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        e eVar;
        M m5 = this.f4781p;
        if (m5 == null && (eVar = (e) getLastNonConfigurationInstance()) != null) {
            m5 = eVar.f4806a;
        }
        if (m5 == null) {
            return null;
        }
        ?? obj = new Object();
        obj.f4806a = m5;
        return obj;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        t tVar = this.f4779n;
        if (tVar != null) {
            tVar.g();
        }
        super.onSaveInstanceState(bundle);
        this.f4780o.e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i6) {
        super.onTrimMemory(i6);
        Iterator it = this.f4787v.iterator();
        while (it.hasNext()) {
            ((L.f) it.next()).a(Integer.valueOf(i6));
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (i.r()) {
                i.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // androidx.lifecycle.InterfaceC0205h
    public final u s() {
        C1699b c1699b = new C1699b(C1698a.f21040l);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = (LinkedHashMap) c1699b.f811k;
        if (application != null) {
            linkedHashMap.put(L.f6265a, getApplication());
        }
        linkedHashMap.put(F.f6250a, this);
        linkedHashMap.put(F.f6251b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(F.f6252c, getIntent().getExtras());
        }
        return c1699b;
    }

    @Override // android.app.Activity
    public void setContentView(int i6) {
        z();
        super.setContentView(i6);
    }

    @Override // androidx.lifecycle.N
    public final M t() {
        if (getApplication() != null) {
            if (this.f4781p == null) {
                e eVar = (e) getLastNonConfigurationInstance();
                if (eVar != null) {
                    this.f4781p = eVar.f4806a;
                }
                if (this.f4781p == null) {
                    this.f4781p = new M();
                }
            }
            return this.f4781p;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Override // androidx.core.app.ComponentActivity, androidx.lifecycle.r
    public final t u() {
        return this.f4779n;
    }

    public final void y(InterfaceC1697a interfaceC1697a) {
        l lVar = this.f4777l;
        if (((ComponentActivity) lVar.f4263k) != null) {
            interfaceC1697a.a();
        }
        ((CopyOnWriteArraySet) lVar.f4264l).add(interfaceC1697a);
    }

    public final void z() {
        View decorView = getWindow().getDecorView();
        I4.d.e(decorView, "<this>");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        I4.d.e(decorView2, "<this>");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        I4.d.e(decorView3, "<this>");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        I4.d.e(decorView4, "<this>");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        z();
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z5, Configuration configuration) {
        Iterator it = this.f4789x.iterator();
        while (it.hasNext()) {
            L.f fVar = (L.f) it.next();
            I4.d.e(configuration, "newConfig");
            fVar.a(new j(1));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z5, Configuration configuration) {
        Iterator it = this.f4790y.iterator();
        while (it.hasNext()) {
            L.f fVar = (L.f) it.next();
            I4.d.e(configuration, "newConfig");
            fVar.a(new P2.e(2));
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        z();
        super.setContentView(view, layoutParams);
    }

    public ComponentActivity(int i6) {
        this();
        this.f4783r = i6;
    }
}
