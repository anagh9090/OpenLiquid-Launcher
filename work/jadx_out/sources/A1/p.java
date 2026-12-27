package A1;

import T4.InterfaceC0124e;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Messenger;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C0431ad;
import com.google.android.renderscript.R;
import h5.AbstractC1800d;
import h5.AbstractC1805i;
import h5.InterfaceC1801e;
import h5.InterfaceC1806j;
import h5.N;
import java.lang.annotation.Annotation;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import k0.AbstractC1854a;
import m.AbstractC1905b0;
import m.C1935q0;
import m.C1944x;
import m.E0;
import m2.C1949a;
import p2.C2004a;

/* loaded from: classes.dex */
public final class p implements V1.k {

    /* renamed from: k, reason: collision with root package name */
    public final Object f52k;

    /* renamed from: l, reason: collision with root package name */
    public Object f53l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f54m;

    /* renamed from: n, reason: collision with root package name */
    public Object f55n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f56o;

    /* renamed from: p, reason: collision with root package name */
    public Object f57p;

    public p(C1949a c1949a, M.f fVar, m2.h hVar, m2.o oVar, j2.i iVar, V1.i iVar2) {
        this.f54m = c1949a;
        this.f52k = fVar;
        this.f53l = hVar;
        this.f55n = oVar;
        this.f56o = iVar;
        this.f57p = iVar2;
    }

    public static boolean a(int[] iArr, int i6) {
        for (int i7 : iArr) {
            if (i7 == i6) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList d(Context context, int i6) {
        int c6 = E0.c(context, R.attr.colorControlHighlight);
        return new ColorStateList(new int[][]{E0.f22372b, E0.f22374d, E0.f22373c, E0.f22375f}, new int[]{E0.b(context, R.attr.colorButtonNormal), H.a.g(c6, i6), H.a.g(c6, i6), i6});
    }

    public static LayerDrawable f(C1935q0 c1935q0, Context context, int i6) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i6);
        Drawable g = c1935q0.g(context, R.drawable.abc_star_black_48dp);
        Drawable g5 = c1935q0.g(context, R.drawable.abc_star_half_black_48dp);
        if ((g instanceof BitmapDrawable) && g.getIntrinsicWidth() == dimensionPixelSize && g.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) g;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            g.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            g.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((g5 instanceof BitmapDrawable) && g5.getIntrinsicWidth() == dimensionPixelSize && g5.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) g5;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            g5.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            g5.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static void j(Drawable drawable, int i6, PorterDuff.Mode mode) {
        if (AbstractC1905b0.a(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = C1944x.f22656b;
        }
        drawable.setColorFilter(C1944x.c(i6, mode));
    }

    @Override // V1.k
    public void D(Object obj, Object obj2) {
        C1949a c1949a = (C1949a) this.f54m;
        M.f fVar = (M.f) this.f52k;
        m2.h hVar = (m2.h) this.f53l;
        m2.o oVar = (m2.o) this.f55n;
        j2.i iVar = (j2.i) this.f56o;
        V1.i iVar2 = (V1.i) this.f57p;
        j2.h hVar2 = (j2.h) obj;
        c1949a.getClass();
        m2.j jVar = new m2.j((r2.g) obj2, new C0431ad(c1949a, fVar, hVar, oVar, 12));
        iVar.f21887t = c1949a.f3539l;
        synchronized (hVar2.f21875A) {
            hVar2.f21875A.x(iVar, iVar2, jVar);
        }
    }

    public InterfaceC1801e b(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = (List) this.f56o;
        int indexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i6 = indexOf; i6 < size; i6++) {
            InterfaceC1801e a6 = ((AbstractC1800d) list.get(i6)).a(type, annotationArr);
            if (a6 != null) {
                return a6;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((AbstractC1800d) list.get(indexOf)).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public Object c(Class cls) {
        if (cls.isInterface()) {
            ArrayDeque arrayDeque = new ArrayDeque(1);
            arrayDeque.add(cls);
            while (!arrayDeque.isEmpty()) {
                Class cls2 = (Class) arrayDeque.removeFirst();
                if (cls2.getTypeParameters().length != 0) {
                    StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                    sb.append(cls2.getName());
                    if (cls2 != cls) {
                        sb.append(" which is an interface of ");
                        sb.append(cls.getName());
                    }
                    throw new IllegalArgumentException(sb.toString());
                }
                Collections.addAll(arrayDeque, cls2.getInterfaces());
            }
            return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new N(this, cls));
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    public void e() {
        Messenger messenger;
        android.support.v4.media.b bVar = ((android.support.v4.media.e) this.f57p).f4733a;
        m2.h hVar = bVar.f4730f;
        if (hVar != null && (messenger = bVar.g) != null) {
            try {
                hVar.d0(7, null, messenger);
            } catch (RemoteException unused) {
            }
        }
        bVar.f4727b.disconnect();
        ((BroadcastReceiver.PendingResult) this.f56o).finish();
    }

    public ColorStateList g(Context context, int i6) {
        if (i6 == R.drawable.abc_edit_text_material) {
            return c2.a.p(context, R.color.abc_tint_edittext);
        }
        if (i6 == R.drawable.abc_switch_track_mtrl_alpha) {
            return c2.a.p(context, R.color.abc_tint_switch_track);
        }
        if (i6 == R.drawable.abc_switch_thumb_material) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d6 = E0.d(context, R.attr.colorSwitchThumbNormal);
            if (d6 != null && d6.isStateful()) {
                int[] iArr3 = E0.f22372b;
                iArr[0] = iArr3;
                iArr2[0] = d6.getColorForState(iArr3, 0);
                iArr[1] = E0.e;
                iArr2[1] = E0.c(context, R.attr.colorControlActivated);
                iArr[2] = E0.f22375f;
                iArr2[2] = d6.getDefaultColor();
            } else {
                iArr[0] = E0.f22372b;
                iArr2[0] = E0.b(context, R.attr.colorSwitchThumbNormal);
                iArr[1] = E0.e;
                iArr2[1] = E0.c(context, R.attr.colorControlActivated);
                iArr[2] = E0.f22375f;
                iArr2[2] = E0.c(context, R.attr.colorSwitchThumbNormal);
            }
            return new ColorStateList(iArr, iArr2);
        }
        if (i6 == R.drawable.abc_btn_default_mtrl_shape) {
            return d(context, E0.c(context, R.attr.colorButtonNormal));
        }
        if (i6 == R.drawable.abc_btn_borderless_material) {
            return d(context, 0);
        }
        if (i6 == R.drawable.abc_btn_colored_material) {
            return d(context, E0.c(context, R.attr.colorAccent));
        }
        if (i6 != R.drawable.abc_spinner_mtrl_am_alpha && i6 != R.drawable.abc_spinner_textfield_background_material) {
            if (a((int[]) this.f52k, i6)) {
                return E0.d(context, R.attr.colorControlNormal);
            }
            if (a((int[]) this.f56o, i6)) {
                return c2.a.p(context, R.color.abc_tint_default);
            }
            if (a((int[]) this.f57p, i6)) {
                return c2.a.p(context, R.color.abc_tint_btn_checkable);
            }
            if (i6 == R.drawable.abc_seekbar_thumb_material) {
                return c2.a.p(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        return c2.a.p(context, R.color.abc_tint_spinner);
    }

    public InterfaceC1806j h(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        List list = (List) this.f55n;
        int indexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i6 = indexOf; i6 < size; i6++) {
            InterfaceC1806j a6 = ((AbstractC1805i) list.get(i6)).a(type);
            if (a6 != null) {
                return a6;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((AbstractC1805i) list.get(indexOf)).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public InterfaceC1806j i(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = (List) this.f55n;
        int indexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i6 = indexOf; i6 < size; i6++) {
            InterfaceC1806j b2 = ((AbstractC1805i) list.get(i6)).b(type, annotationArr, this);
            if (b2 != null) {
                return b2;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((AbstractC1805i) list.get(indexOf)).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public void k(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        List list = (List) this.f55n;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((AbstractC1805i) list.get(i6)).getClass();
        }
    }

    public p(Context context, String str) {
        String concat;
        this.f54m = context.getApplicationContext();
        this.f52k = str;
        this.f57p = new TreeMap();
        String packageName = context.getPackageName();
        try {
            concat = packageName + "-" + c2.b.a(context).e(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            E1.k.f();
            concat = String.valueOf(packageName).concat("-missing");
        }
        this.f56o = concat;
    }

    public p(Set set, String str, String str2) {
        C2004a c2004a = C2004a.f23435b;
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f54m = unmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f52k = str;
        this.f53l = str2;
        this.f56o = c2004a;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.f55n = Collections.unmodifiableSet(hashSet);
            return;
        }
        throw AbstractC1854a.m(it);
    }

    public p() {
        this.f54m = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
        this.f52k = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.f53l = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
        this.f55n = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
        this.f56o = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.f57p = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }

    public p(InterfaceC0124e interfaceC0124e, T4.r rVar, List list, List list2, Executor executor) {
        this.f54m = new ConcurrentHashMap();
        this.f52k = interfaceC0124e;
        this.f53l = rVar;
        this.f55n = list;
        this.f56o = list2;
        this.f57p = executor;
    }

    public p(BroadcastReceiver.PendingResult pendingResult, Context context, Intent intent) {
        this.f52k = new android.support.v4.media.f(new R0.f(24, this));
        this.f54m = context;
        this.f55n = intent;
        this.f56o = pendingResult;
    }
}
