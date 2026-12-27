package l;

import O.AbstractC0070c;
import O.T;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: l.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class MenuC1884k implements Menu {

    /* renamed from: I, reason: collision with root package name */
    public static final int[] f22180I = {1, 4, 5, 3, 2, 0};

    /* renamed from: F, reason: collision with root package name */
    public m f22186F;

    /* renamed from: H, reason: collision with root package name */
    public boolean f22188H;

    /* renamed from: k, reason: collision with root package name */
    public final Context f22189k;

    /* renamed from: l, reason: collision with root package name */
    public final Resources f22190l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f22191m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f22192n;

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC1882i f22193o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f22194p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f22195q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f22196r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f22197s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f22198t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f22199u;

    /* renamed from: w, reason: collision with root package name */
    public CharSequence f22201w;

    /* renamed from: x, reason: collision with root package name */
    public Drawable f22202x;

    /* renamed from: y, reason: collision with root package name */
    public View f22203y;

    /* renamed from: v, reason: collision with root package name */
    public int f22200v = 0;

    /* renamed from: z, reason: collision with root package name */
    public boolean f22204z = false;

    /* renamed from: A, reason: collision with root package name */
    public boolean f22181A = false;

    /* renamed from: B, reason: collision with root package name */
    public boolean f22182B = false;

    /* renamed from: C, reason: collision with root package name */
    public boolean f22183C = false;

    /* renamed from: D, reason: collision with root package name */
    public final ArrayList f22184D = new ArrayList();

    /* renamed from: E, reason: collision with root package name */
    public final CopyOnWriteArrayList f22185E = new CopyOnWriteArrayList();

    /* renamed from: G, reason: collision with root package name */
    public boolean f22187G = false;

    public MenuC1884k(Context context) {
        boolean z5;
        boolean z6 = false;
        this.f22189k = context;
        Resources resources = context.getResources();
        this.f22190l = resources;
        this.f22194p = new ArrayList();
        this.f22195q = new ArrayList();
        this.f22196r = true;
        this.f22197s = new ArrayList();
        this.f22198t = new ArrayList();
        this.f22199u = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = T.f2218a;
            if (Build.VERSION.SDK_INT >= 28) {
                z5 = D.x.p(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                if (identifier != 0 && resources2.getBoolean(identifier)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            if (z5) {
                z6 = true;
            }
        }
        this.f22192n = z6;
    }

    public final m a(int i6, int i7, int i8, CharSequence charSequence) {
        int i9;
        int i10 = ((-65536) & i8) >> 16;
        if (i10 >= 0 && i10 < 6) {
            int i11 = (f22180I[i10] << 16) | (65535 & i8);
            m mVar = new m(this, i6, i7, i8, i11, charSequence, this.f22200v);
            ArrayList arrayList = this.f22194p;
            int size = arrayList.size() - 1;
            while (true) {
                if (size >= 0) {
                    if (((m) arrayList.get(size)).f22224n <= i11) {
                        i9 = size + 1;
                        break;
                    }
                    size--;
                } else {
                    i9 = 0;
                    break;
                }
            }
            arrayList.add(i9, mVar);
            p(true);
            return mVar;
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i6, int i7, int i8, ComponentName componentName, Intent[] intentArr, Intent intent, int i9, MenuItem[] menuItemArr) {
        int i10;
        Intent intent2;
        int i11;
        PackageManager packageManager = this.f22189k.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        if (queryIntentActivityOptions != null) {
            i10 = queryIntentActivityOptions.size();
        } else {
            i10 = 0;
        }
        if ((i9 & 1) == 0) {
            removeGroup(i6);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i12);
            int i13 = resolveInfo.specificIndex;
            if (i13 < 0) {
                intent2 = intent;
            } else {
                intent2 = intentArr[i13];
            }
            Intent intent3 = new Intent(intent2);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent3.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            m a6 = a(i6, i7, i8, resolveInfo.loadLabel(packageManager));
            a6.setIcon(resolveInfo.loadIcon(packageManager));
            a6.f22227q = intent3;
            if (menuItemArr != null && (i11 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i11] = a6;
            }
        }
        return i10;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(w wVar, Context context) {
        this.f22185E.add(new WeakReference(wVar));
        wVar.i(context, this);
        this.f22199u = true;
    }

    public final void c(boolean z5) {
        if (this.f22183C) {
            return;
        }
        this.f22183C = true;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f22185E;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            w wVar = (w) weakReference.get();
            if (wVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                wVar.e(this, z5);
            }
        }
        this.f22183C = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        m mVar = this.f22186F;
        if (mVar != null) {
            d(mVar);
        }
        this.f22194p.clear();
        p(true);
    }

    public final void clearHeader() {
        this.f22202x = null;
        this.f22201w = null;
        this.f22203y = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(m mVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f22185E;
        boolean z5 = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f22186F == mVar) {
            w();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                w wVar = (w) weakReference.get();
                if (wVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z5 = wVar.m(mVar);
                    if (z5) {
                        break;
                    }
                }
            }
            v();
            if (z5) {
                this.f22186F = null;
            }
        }
        return z5;
    }

    public boolean e(MenuC1884k menuC1884k, MenuItem menuItem) {
        InterfaceC1882i interfaceC1882i = this.f22193o;
        if (interfaceC1882i != null && interfaceC1882i.b(menuC1884k, menuItem)) {
            return true;
        }
        return false;
    }

    public boolean f(m mVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f22185E;
        boolean z5 = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        w();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            w wVar = (w) weakReference.get();
            if (wVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z5 = wVar.h(mVar);
                if (z5) {
                    break;
                }
            }
        }
        v();
        if (z5) {
            this.f22186F = mVar;
        }
        return z5;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i6) {
        MenuItem findItem;
        ArrayList arrayList = this.f22194p;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            m mVar = (m) arrayList.get(i7);
            if (mVar.f22221k == i6) {
                return mVar;
            }
            if (mVar.hasSubMenu() && (findItem = mVar.f22235y.findItem(i6)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public final m g(int i6, KeyEvent keyEvent) {
        char c6;
        ArrayList arrayList = this.f22184D;
        arrayList.clear();
        h(arrayList, i6, keyEvent);
        if (!arrayList.isEmpty()) {
            int metaState = keyEvent.getMetaState();
            KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
            keyEvent.getKeyData(keyData);
            int size = arrayList.size();
            if (size == 1) {
                return (m) arrayList.get(0);
            }
            boolean n2 = n();
            for (int i7 = 0; i7 < size; i7++) {
                m mVar = (m) arrayList.get(i7);
                if (n2) {
                    c6 = mVar.f22230t;
                } else {
                    c6 = mVar.f22228r;
                }
                char[] cArr = keyData.meta;
                if ((c6 == cArr[0] && (metaState & 2) == 0) || ((c6 == cArr[2] && (metaState & 2) != 0) || (n2 && c6 == '\b' && i6 == 67))) {
                    return mVar;
                }
            }
            return null;
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i6) {
        return (MenuItem) this.f22194p.get(i6);
    }

    public final void h(ArrayList arrayList, int i6, KeyEvent keyEvent) {
        char c6;
        int i7;
        boolean n2 = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i6 == 67) {
            ArrayList arrayList2 = this.f22194p;
            int size = arrayList2.size();
            for (int i8 = 0; i8 < size; i8++) {
                m mVar = (m) arrayList2.get(i8);
                if (mVar.hasSubMenu()) {
                    mVar.f22235y.h(arrayList, i6, keyEvent);
                }
                if (n2) {
                    c6 = mVar.f22230t;
                } else {
                    c6 = mVar.f22228r;
                }
                if (n2) {
                    i7 = mVar.f22231u;
                } else {
                    i7 = mVar.f22229s;
                }
                if ((modifiers & 69647) == (i7 & 69647) && c6 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c6 == cArr[0] || c6 == cArr[2] || (n2 && c6 == '\b' && i6 == 67)) && mVar.isEnabled()) {
                        arrayList.add(mVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (!this.f22188H) {
            ArrayList arrayList = this.f22194p;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (((m) arrayList.get(i6)).isVisible()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void i() {
        ArrayList l2 = l();
        if (!this.f22199u) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f22185E;
        Iterator it = copyOnWriteArrayList.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            w wVar = (w) weakReference.get();
            if (wVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z5 |= wVar.j();
            }
        }
        ArrayList arrayList = this.f22197s;
        ArrayList arrayList2 = this.f22198t;
        if (z5) {
            arrayList.clear();
            arrayList2.clear();
            int size = l2.size();
            for (int i6 = 0; i6 < size; i6++) {
                m mVar = (m) l2.get(i6);
                if ((mVar.f22215H & 32) == 32) {
                    arrayList.add(mVar);
                } else {
                    arrayList2.add(mVar);
                }
            }
        } else {
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(l());
        }
        this.f22199u = false;
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i6, KeyEvent keyEvent) {
        if (g(i6, keyEvent) != null) {
            return true;
        }
        return false;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public final ArrayList l() {
        boolean z5 = this.f22196r;
        ArrayList arrayList = this.f22195q;
        if (!z5) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f22194p;
        int size = arrayList2.size();
        for (int i6 = 0; i6 < size; i6++) {
            m mVar = (m) arrayList2.get(i6);
            if (mVar.isVisible()) {
                arrayList.add(mVar);
            }
        }
        this.f22196r = false;
        this.f22199u = true;
        return arrayList;
    }

    public boolean m() {
        return this.f22187G;
    }

    public boolean n() {
        return this.f22191m;
    }

    public boolean o() {
        return this.f22192n;
    }

    public void p(boolean z5) {
        if (!this.f22204z) {
            if (z5) {
                this.f22196r = true;
                this.f22199u = true;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.f22185E;
            if (!copyOnWriteArrayList.isEmpty()) {
                w();
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    w wVar = (w) weakReference.get();
                    if (wVar == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else {
                        wVar.d();
                    }
                }
                v();
                return;
            }
            return;
        }
        this.f22181A = true;
        if (z5) {
            this.f22182B = true;
        }
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i6, int i7) {
        return q(findItem(i6), null, i7);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i6, KeyEvent keyEvent, int i7) {
        boolean z5;
        m g = g(i6, keyEvent);
        if (g != null) {
            z5 = q(g, null, i7);
        } else {
            z5 = false;
        }
        if ((i7 & 2) != 0) {
            c(true);
        }
        return z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(MenuItem menuItem, w wVar, int i6) {
        boolean z5;
        AbstractC0070c abstractC0070c;
        boolean z6;
        m mVar = (m) menuItem;
        boolean z7 = false;
        if (mVar == null || !mVar.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = mVar.f22236z;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(mVar)) {
            MenuC1884k menuC1884k = mVar.f22234x;
            if (!menuC1884k.e(menuC1884k, mVar)) {
                Intent intent = mVar.f22227q;
                if (intent != null) {
                    try {
                        menuC1884k.f22189k.startActivity(intent);
                    } catch (ActivityNotFoundException unused) {
                    }
                }
                AbstractC0070c abstractC0070c2 = mVar.f22218K;
                if (abstractC0070c2 == null || !abstractC0070c2.e()) {
                    z5 = false;
                    abstractC0070c = mVar.f22218K;
                    if (abstractC0070c == null && abstractC0070c.a()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (!mVar.e()) {
                        z5 |= mVar.expandActionView();
                        if (z5) {
                            c(true);
                        }
                    } else if (!mVar.hasSubMenu() && !z6) {
                        if ((i6 & 1) == 0) {
                            c(true);
                        }
                    } else {
                        if ((i6 & 4) == 0) {
                            c(false);
                        }
                        if (!mVar.hasSubMenu()) {
                            SubMenuC1873C subMenuC1873C = new SubMenuC1873C(this.f22189k, this, mVar);
                            mVar.f22235y = subMenuC1873C;
                            subMenuC1873C.setHeaderTitle(mVar.f22225o);
                        }
                        SubMenuC1873C subMenuC1873C2 = mVar.f22235y;
                        if (z6) {
                            abstractC0070c.f(subMenuC1873C2);
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList = this.f22185E;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (wVar != null) {
                                z7 = wVar.l(subMenuC1873C2);
                            }
                            Iterator it = copyOnWriteArrayList.iterator();
                            while (it.hasNext()) {
                                WeakReference weakReference = (WeakReference) it.next();
                                w wVar2 = (w) weakReference.get();
                                if (wVar2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!z7) {
                                    z7 = wVar2.l(subMenuC1873C2);
                                }
                            }
                        }
                        z5 |= z7;
                        if (!z5) {
                            c(true);
                        }
                    }
                    return z5;
                }
            }
        }
        z5 = true;
        abstractC0070c = mVar.f22218K;
        if (abstractC0070c == null) {
        }
        z6 = false;
        if (!mVar.e()) {
        }
        return z5;
    }

    public final void r(w wVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f22185E;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            w wVar2 = (w) weakReference.get();
            if (wVar2 == null || wVar2 == wVar) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i6) {
        ArrayList arrayList = this.f22194p;
        int size = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i8 < size) {
                if (((m) arrayList.get(i8)).f22222l == i6) {
                    break;
                } else {
                    i8++;
                }
            } else {
                i8 = -1;
                break;
            }
        }
        if (i8 >= 0) {
            int size2 = arrayList.size() - i8;
            while (true) {
                int i9 = i7 + 1;
                if (i7 >= size2 || ((m) arrayList.get(i8)).f22222l != i6) {
                    break;
                }
                if (i8 >= 0) {
                    ArrayList arrayList2 = this.f22194p;
                    if (i8 < arrayList2.size()) {
                        arrayList2.remove(i8);
                    }
                }
                i7 = i9;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i6) {
        ArrayList arrayList = this.f22194p;
        int size = arrayList.size();
        int i7 = 0;
        while (true) {
            if (i7 < size) {
                if (((m) arrayList.get(i7)).f22221k == i6) {
                    break;
                } else {
                    i7++;
                }
            } else {
                i7 = -1;
                break;
            }
        }
        if (i7 >= 0) {
            ArrayList arrayList2 = this.f22194p;
            if (i7 < arrayList2.size()) {
                arrayList2.remove(i7);
                p(true);
            }
        }
    }

    public final void s(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
            int size = this.f22194p.size();
            for (int i6 = 0; i6 < size; i6++) {
                MenuItem item = getItem(i6);
                View actionView = item.getActionView();
                if (actionView != null && actionView.getId() != -1) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((SubMenuC1873C) item.getSubMenu()).s(bundle);
                }
            }
            int i7 = bundle.getInt("android:menu:expandedactionview");
            if (i7 > 0 && (findItem = findItem(i7)) != null) {
                findItem.expandActionView();
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i6, boolean z5, boolean z6) {
        ArrayList arrayList = this.f22194p;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            m mVar = (m) arrayList.get(i7);
            if (mVar.f22222l == i6) {
                mVar.f(z6);
                mVar.setCheckable(z5);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z5) {
        this.f22187G = z5;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i6, boolean z5) {
        ArrayList arrayList = this.f22194p;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            m mVar = (m) arrayList.get(i7);
            if (mVar.f22222l == i6) {
                mVar.setEnabled(z5);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i6, boolean z5) {
        int i7;
        ArrayList arrayList = this.f22194p;
        int size = arrayList.size();
        boolean z6 = false;
        for (int i8 = 0; i8 < size; i8++) {
            m mVar = (m) arrayList.get(i8);
            if (mVar.f22222l == i6) {
                int i9 = mVar.f22215H;
                int i10 = i9 & (-9);
                if (z5) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                int i11 = i10 | i7;
                mVar.f22215H = i11;
                if (i9 != i11) {
                    z6 = true;
                }
            }
        }
        if (z6) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z5) {
        this.f22191m = z5;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f22194p.size();
    }

    public final void t(Bundle bundle) {
        int size = this.f22194p.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = getItem(i6);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC1873C) item.getSubMenu()).t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void u(int i6, CharSequence charSequence, int i7, Drawable drawable, View view) {
        if (view != null) {
            this.f22203y = view;
            this.f22201w = null;
            this.f22202x = null;
        } else {
            if (i6 > 0) {
                this.f22201w = this.f22190l.getText(i6);
            } else if (charSequence != null) {
                this.f22201w = charSequence;
            }
            if (i7 > 0) {
                this.f22202x = this.f22189k.getDrawable(i7);
            } else if (drawable != null) {
                this.f22202x = drawable;
            }
            this.f22203y = null;
        }
        p(false);
    }

    public final void v() {
        this.f22204z = false;
        if (this.f22181A) {
            this.f22181A = false;
            p(this.f22182B);
        }
    }

    public final void w() {
        if (!this.f22204z) {
            this.f22204z = true;
            this.f22181A = false;
            this.f22182B = false;
        }
    }

    @Override // android.view.Menu
    public final MenuItem add(int i6) {
        return a(0, 0, 0, this.f22190l.getString(i6));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i6) {
        return addSubMenu(0, 0, 0, this.f22190l.getString(i6));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i6, int i7, int i8, CharSequence charSequence) {
        return a(i6, i7, i8, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, CharSequence charSequence) {
        m a6 = a(i6, i7, i8, charSequence);
        SubMenuC1873C subMenuC1873C = new SubMenuC1873C(this.f22189k, this, a6);
        a6.f22235y = subMenuC1873C;
        subMenuC1873C.setHeaderTitle(a6.f22225o);
        return subMenuC1873C;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i6, int i7, int i8, int i9) {
        return a(i6, i7, i8, this.f22190l.getString(i9));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i6, int i7, int i8, int i9) {
        return addSubMenu(i6, i7, i8, this.f22190l.getString(i9));
    }

    public MenuC1884k k() {
        return this;
    }
}
