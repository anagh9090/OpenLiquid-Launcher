package t3;

import B3.l;
import B3.o;
import B3.w;
import D3.i;
import android.content.ComponentName;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.C1557b2;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.DeleteDropTarget;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.Folder;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.W2;
import com.luutinhit.launcher6.appslibrary.m;
import com.luutinhit.launcher6.appslibrary.y;
import com.luutinhit.launcher6.compat.q;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.activity.ProtectAppsActivity;
import com.luutinhit.launcherios.activity.u;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import m3.InterfaceC1961i;
import w3.P;
import w3.k0;

/* renamed from: t3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC2135e extends LiquidGlassView implements SharedPreferences.OnSharedPreferenceChangeListener, InterfaceC1961i {

    /* renamed from: A1, reason: collision with root package name */
    public static final /* synthetic */ int f24152A1 = 0;

    /* renamed from: P0, reason: collision with root package name */
    public boolean f24153P0;

    /* renamed from: Q0, reason: collision with root package name */
    public final Launcher f24154Q0;

    /* renamed from: R0, reason: collision with root package name */
    public final k0 f24155R0;

    /* renamed from: S0, reason: collision with root package name */
    public FrameLayout f24156S0;

    /* renamed from: T0, reason: collision with root package name */
    public int f24157T0;
    public int U0;

    /* renamed from: V0, reason: collision with root package name */
    public int f24158V0;

    /* renamed from: W0, reason: collision with root package name */
    public int f24159W0;

    /* renamed from: X0, reason: collision with root package name */
    public final int f24160X0;

    /* renamed from: Y0, reason: collision with root package name */
    public float f24161Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public boolean f24162Z0;

    /* renamed from: a1, reason: collision with root package name */
    public boolean f24163a1;

    /* renamed from: b1, reason: collision with root package name */
    public final LauncherApps f24164b1;

    /* renamed from: c1, reason: collision with root package name */
    public final FrameLayout.LayoutParams f24165c1;

    /* renamed from: d1, reason: collision with root package name */
    public C2136f f24166d1;

    /* renamed from: e1, reason: collision with root package name */
    public C2136f f24167e1;

    /* renamed from: f1, reason: collision with root package name */
    public C2136f f24168f1;

    /* renamed from: g1, reason: collision with root package name */
    public C2136f f24169g1;
    public C2136f h1;

    /* renamed from: i1, reason: collision with root package name */
    public C2136f f24170i1;
    public final C2136f[] j1;

    /* renamed from: k1, reason: collision with root package name */
    public int f24171k1;

    /* renamed from: l1, reason: collision with root package name */
    public int f24172l1;
    public boolean m1;

    /* renamed from: n1, reason: collision with root package name */
    public boolean f24173n1;

    /* renamed from: o1, reason: collision with root package name */
    public final int[] f24174o1;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f24175p1;

    /* renamed from: q1, reason: collision with root package name */
    public GradientDrawable f24176q1;

    /* renamed from: r1, reason: collision with root package name */
    public Bitmap f24177r1;

    /* renamed from: s1, reason: collision with root package name */
    public final C2133c f24178s1;

    /* renamed from: t1, reason: collision with root package name */
    public final float f24179t1;

    /* renamed from: u1, reason: collision with root package name */
    public final Handler f24180u1;

    /* renamed from: v1, reason: collision with root package name */
    public final l f24181v1;
    public int w1;

    /* renamed from: x1, reason: collision with root package name */
    public final o f24182x1;

    /* renamed from: y1, reason: collision with root package name */
    public final u f24183y1;

    /* renamed from: z1, reason: collision with root package name */
    public InterfaceC2134d f24184z1;

    public SharedPreferencesOnSharedPreferenceChangeListenerC2135e(Launcher launcher, int i6, int i7) {
        super(launcher, null);
        float h6;
        this.f24153P0 = false;
        this.f24162Z0 = false;
        this.f24163a1 = false;
        this.f24164b1 = null;
        this.j1 = new C2136f[4];
        this.f24171k1 = 0;
        this.f24172l1 = 0;
        this.m1 = true;
        this.f24173n1 = true;
        this.f24174o1 = new int[2];
        this.f24175p1 = false;
        this.f24180u1 = new Handler(LauncherModel.f17119A.getLooper());
        this.f24181v1 = new l(29, this);
        this.w1 = 0;
        this.f24182x1 = new o(this, 7);
        this.f24183y1 = new u(16, this);
        float f6 = launcher.getResources().getDisplayMetrics().density;
        this.f24178s1 = new C2133c(this, f6);
        this.f24179t1 = f6 * 5.5f;
        setRefractionHeightFraction(0.45f);
        setRefractionAmountFraction(0.45f);
        this.f24160X0 = i6;
        this.f24154Q0 = launcher;
        this.f24155R0 = launcher.getTinyDB();
        if (f3.e) {
            this.f24164b1 = (LauncherApps) launcher.getSystemService("launcherapps");
        }
        setFocusable(true);
        setClickable(true);
        setFocusableInTouchMode(true);
        setFollowGlobalGlassStyleWhenIgnored(true);
        if (launcher.getDeviceProfile() != null) {
            h6 = launcher.getDeviceProfile().f17800c;
        } else {
            h6 = C1555b0.h(launcher);
        }
        this.f24161Y0 = h6;
        setCornerRadius(h6);
        setRefractionHeightFraction(0.24f);
        setRefractionAmountFraction(0.22f);
        setDepthEffect(0.9f);
        setChromaticAberration(0.35f);
        setStrokeWidthPx(launcher.getResources().getDimension(R.dimen.icon_glass_stroke_width));
        DragLayer.LayoutParams layoutParams = new DragLayer.LayoutParams(i6, i7);
        layoutParams.f16730d = true;
        ((FrameLayout.LayoutParams) layoutParams).gravity = 8388659;
        ((FrameLayout.LayoutParams) layoutParams).bottomMargin = -2;
        setLayoutParams(layoutParams);
        this.f24165c1 = new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen.shortcut_info_item_height));
        i0();
        j0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        r5 = r4.getShortLabel();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList o0(List list) {
        CharSequence shortLabel;
        String id;
        CharSequence shortLabel2;
        String id2;
        ArrayList arrayList = new ArrayList(4);
        if (list != null && !list.isEmpty() && f3.e) {
            for (int i6 = 0; i6 < list.size() && arrayList.size() < 4; i6++) {
                ShortcutInfo b2 = Q.a.b(list.get(i6));
                if (b2 != null && shortLabel != null && shortLabel.length() != 0) {
                    String charSequence = shortLabel.toString();
                    id = b2.getId();
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            ShortcutInfo b6 = Q.a.b(arrayList.get(i7));
                            shortLabel2 = b6.getShortLabel();
                            id2 = b6.getId();
                            if (!id.equals(id2) && (shortLabel2 == null || !charSequence.contentEquals(shortLabel2))) {
                                i7++;
                            }
                        } else {
                            arrayList.add(b2);
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final boolean E() {
        return false;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C2133c c2133c;
        Path smoothPath;
        if (!this.f24173n1) {
            return;
        }
        if (B() && (((c2133c = this.f24178s1) == null || !c2133c.f24139n) && (smoothPath = getSmoothPath()) != null && !smoothPath.isEmpty())) {
            float glassLeft = getGlassLeft();
            float glassTop = getGlassTop();
            int save = canvas.save();
            if (glassLeft == 0.0f && glassTop == 0.0f) {
                canvas.clipPath(smoothPath);
            } else {
                canvas.translate(glassLeft, glassTop);
                canvas.clipPath(smoothPath);
                canvas.translate(-glassLeft, -glassTop);
            }
            super.dispatchDraw(canvas);
            canvas.restoreToCount(save);
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void draw(Canvas canvas) {
        if (this.f24175p1) {
            return;
        }
        super.draw(canvas);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f24173n1;
    }

    public final void i0() {
        boolean z5 = this.f24162Z0;
        Launcher launcher = this.f24154Q0;
        C2136f c2136f = new C2136f(launcher, z5, false);
        this.f24169g1 = c2136f;
        c2136f.setId(R.id.about_shortcut);
        this.f24169g1.setText(R.string.info_target_label);
        this.f24169g1.setIcon(R.drawable.ic_about);
        final int i6 = 0;
        this.f24169g1.setOnClickListener(new View.OnClickListener(this) { // from class: t3.a

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ SharedPreferencesOnSharedPreferenceChangeListenerC2135e f24119l;

            {
                this.f24119l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q b2;
                switch (i6) {
                    case 0:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.f24119l;
                        Launcher launcher2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24154Q0;
                        try {
                            FrameLayout frameLayout = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24156S0;
                            if (frameLayout instanceof BubbleTextView) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(((BubbleTextView) frameLayout).getComponentName());
                                Object tag = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24156S0.getTag();
                                if ((tag instanceof AbstractC1584i1) && ((AbstractC1584i1) tag).f18356A != null) {
                                    b2 = ((AbstractC1584i1) tag).f18356A;
                                } else {
                                    b2 = q.b();
                                }
                                launcher2.startApplicationDetailsActivity(unflattenFromString, b2);
                            }
                            l lVar = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24181v1;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.removeCallbacks(lVar);
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.postDelayed(lVar, 689L);
                            return;
                        } catch (Throwable unused) {
                            Toast.makeText(launcher2, R.string.activity_not_found, 0).show();
                            return;
                        }
                    case 1:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e2 = this.f24119l;
                        k0 k0Var = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24155R0;
                        Launcher launcher3 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24154Q0;
                        try {
                            FrameLayout frameLayout2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24156S0;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.m0();
                            if (frameLayout2 instanceof BubbleTextView) {
                                String componentName = ((BubbleTextView) frameLayout2).getComponentName();
                                ArrayList e = k0Var.e("list_hidden_apps");
                                if (!e.contains(componentName)) {
                                    e.add(componentName);
                                    k0Var.j("list_hidden_apps", e);
                                    Intent intent = new Intent("com.luutinhit.launcherios.ACTION_HIDDEN_APPS_IN_WORKSPACE");
                                    intent.putExtra("HIDDEN_APPS_UPDATED", new String[0]);
                                    intent.putExtra("HIDDEN_APPS_REMOVED", new String[]{componentName});
                                    intent.setPackage(launcher3.getPackageName());
                                    launcher3.sendBroadcast(intent);
                                    Toast.makeText(launcher3, R.string.app_hidden_from_workspace, 0).show();
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th.getMessage();
                            return;
                        }
                    case 2:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e3 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e3.m0();
                        InterfaceC2134d interfaceC2134d = sharedPreferencesOnSharedPreferenceChangeListenerC2135e3.f24184z1;
                        if (interfaceC2134d != null) {
                            interfaceC2134d.onShakingAllApps();
                            return;
                        }
                        return;
                    case 3:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e4 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.getClass();
                        try {
                            FrameLayout frameLayout3 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24156S0;
                            if (frameLayout3 instanceof BubbleTextView) {
                                String componentName2 = ((BubbleTextView) frameLayout3).getComponentName();
                                boolean isEmpty = TextUtils.isEmpty(sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24155R0.f("protected_apps_password"));
                                Launcher launcher4 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24154Q0;
                                if (isEmpty) {
                                    sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.m0();
                                    Toast.makeText(launcher4, R.string.protect_apps_setup_password_prompt, 1).show();
                                    Intent intent2 = new Intent(launcher4, (Class<?>) ProtectAppsActivity.class);
                                    intent2.addFlags(268435456);
                                    launcher4.startActivity(intent2);
                                } else {
                                    y.f(launcher4, new m(sharedPreferencesOnSharedPreferenceChangeListenerC2135e4, componentName2));
                                }
                            } else {
                                sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.m0();
                            }
                            return;
                        } catch (Throwable th2) {
                            th2.getMessage();
                            return;
                        }
                    default:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e5 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.getClass();
                        try {
                            FrameLayout frameLayout4 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.f24156S0;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.m0();
                            if (frameLayout4 != null) {
                                Object tag2 = frameLayout4.getTag();
                                Objects.toString(tag2);
                                if (!(tag2 instanceof W2) && !(tag2 instanceof C1558c) && !(tag2 instanceof C1557b2)) {
                                    return;
                                }
                                Pair<ComponentName, Integer> appInfoFlags = Launcher.getAppInfoFlags(tag2);
                                Launcher launcher5 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.f24154Q0;
                                if (appInfoFlags == null && ((tag2 instanceof W2) || (tag2 instanceof C1557b2))) {
                                    AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) tag2;
                                    int i7 = abstractC1584i1.f18358l;
                                    if (i7 == 1 || i7 == 4 || i7 == 5) {
                                        DeleteDropTarget.A(launcher5, abstractC1584i1, frameLayout4);
                                        return;
                                    }
                                    return;
                                }
                                if (appInfoFlags != null) {
                                    if (tag2 instanceof W2) {
                                        launcher5.startApplicationUninstallActivity((ComponentName) appInfoFlags.first, ((Integer) appInfoFlags.second).intValue(), ((W2) tag2).f18356A);
                                        return;
                                    } else {
                                        if (tag2 instanceof C1558c) {
                                            launcher5.startApplicationUninstallActivity((ComponentName) appInfoFlags.first, ((Integer) appInfoFlags.second).intValue(), ((C1558c) tag2).f18356A);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th3) {
                            th3.getMessage();
                            return;
                        }
                }
            }
        });
        C2136f c2136f2 = this.f24169g1;
        FrameLayout.LayoutParams layoutParams = this.f24165c1;
        addView(c2136f2, 0, layoutParams);
        C2136f c2136f3 = new C2136f(launcher, this.f24162Z0, false);
        this.f24167e1 = c2136f3;
        c2136f3.setId(R.id.hidden_shortcut);
        this.f24167e1.setText(R.string.hidden_apps);
        this.f24167e1.setIcon(R.drawable.ic_hidden_path);
        final int i7 = 1;
        this.f24167e1.setOnClickListener(new View.OnClickListener(this) { // from class: t3.a

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ SharedPreferencesOnSharedPreferenceChangeListenerC2135e f24119l;

            {
                this.f24119l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q b2;
                switch (i7) {
                    case 0:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.f24119l;
                        Launcher launcher2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24154Q0;
                        try {
                            FrameLayout frameLayout = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24156S0;
                            if (frameLayout instanceof BubbleTextView) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(((BubbleTextView) frameLayout).getComponentName());
                                Object tag = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24156S0.getTag();
                                if ((tag instanceof AbstractC1584i1) && ((AbstractC1584i1) tag).f18356A != null) {
                                    b2 = ((AbstractC1584i1) tag).f18356A;
                                } else {
                                    b2 = q.b();
                                }
                                launcher2.startApplicationDetailsActivity(unflattenFromString, b2);
                            }
                            l lVar = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24181v1;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.removeCallbacks(lVar);
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.postDelayed(lVar, 689L);
                            return;
                        } catch (Throwable unused) {
                            Toast.makeText(launcher2, R.string.activity_not_found, 0).show();
                            return;
                        }
                    case 1:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e2 = this.f24119l;
                        k0 k0Var = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24155R0;
                        Launcher launcher3 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24154Q0;
                        try {
                            FrameLayout frameLayout2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24156S0;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.m0();
                            if (frameLayout2 instanceof BubbleTextView) {
                                String componentName = ((BubbleTextView) frameLayout2).getComponentName();
                                ArrayList e = k0Var.e("list_hidden_apps");
                                if (!e.contains(componentName)) {
                                    e.add(componentName);
                                    k0Var.j("list_hidden_apps", e);
                                    Intent intent = new Intent("com.luutinhit.launcherios.ACTION_HIDDEN_APPS_IN_WORKSPACE");
                                    intent.putExtra("HIDDEN_APPS_UPDATED", new String[0]);
                                    intent.putExtra("HIDDEN_APPS_REMOVED", new String[]{componentName});
                                    intent.setPackage(launcher3.getPackageName());
                                    launcher3.sendBroadcast(intent);
                                    Toast.makeText(launcher3, R.string.app_hidden_from_workspace, 0).show();
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th.getMessage();
                            return;
                        }
                    case 2:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e3 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e3.m0();
                        InterfaceC2134d interfaceC2134d = sharedPreferencesOnSharedPreferenceChangeListenerC2135e3.f24184z1;
                        if (interfaceC2134d != null) {
                            interfaceC2134d.onShakingAllApps();
                            return;
                        }
                        return;
                    case 3:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e4 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.getClass();
                        try {
                            FrameLayout frameLayout3 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24156S0;
                            if (frameLayout3 instanceof BubbleTextView) {
                                String componentName2 = ((BubbleTextView) frameLayout3).getComponentName();
                                boolean isEmpty = TextUtils.isEmpty(sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24155R0.f("protected_apps_password"));
                                Launcher launcher4 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24154Q0;
                                if (isEmpty) {
                                    sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.m0();
                                    Toast.makeText(launcher4, R.string.protect_apps_setup_password_prompt, 1).show();
                                    Intent intent2 = new Intent(launcher4, (Class<?>) ProtectAppsActivity.class);
                                    intent2.addFlags(268435456);
                                    launcher4.startActivity(intent2);
                                } else {
                                    y.f(launcher4, new m(sharedPreferencesOnSharedPreferenceChangeListenerC2135e4, componentName2));
                                }
                            } else {
                                sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.m0();
                            }
                            return;
                        } catch (Throwable th2) {
                            th2.getMessage();
                            return;
                        }
                    default:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e5 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.getClass();
                        try {
                            FrameLayout frameLayout4 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.f24156S0;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.m0();
                            if (frameLayout4 != null) {
                                Object tag2 = frameLayout4.getTag();
                                Objects.toString(tag2);
                                if (!(tag2 instanceof W2) && !(tag2 instanceof C1558c) && !(tag2 instanceof C1557b2)) {
                                    return;
                                }
                                Pair<ComponentName, Integer> appInfoFlags = Launcher.getAppInfoFlags(tag2);
                                Launcher launcher5 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.f24154Q0;
                                if (appInfoFlags == null && ((tag2 instanceof W2) || (tag2 instanceof C1557b2))) {
                                    AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) tag2;
                                    int i72 = abstractC1584i1.f18358l;
                                    if (i72 == 1 || i72 == 4 || i72 == 5) {
                                        DeleteDropTarget.A(launcher5, abstractC1584i1, frameLayout4);
                                        return;
                                    }
                                    return;
                                }
                                if (appInfoFlags != null) {
                                    if (tag2 instanceof W2) {
                                        launcher5.startApplicationUninstallActivity((ComponentName) appInfoFlags.first, ((Integer) appInfoFlags.second).intValue(), ((W2) tag2).f18356A);
                                        return;
                                    } else {
                                        if (tag2 instanceof C1558c) {
                                            launcher5.startApplicationUninstallActivity((ComponentName) appInfoFlags.first, ((Integer) appInfoFlags.second).intValue(), ((C1558c) tag2).f18356A);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th3) {
                            th3.getMessage();
                            return;
                        }
                }
            }
        });
        addView(this.f24167e1, 1, layoutParams);
        C2136f c2136f4 = new C2136f(launcher, this.f24162Z0, false);
        this.f24166d1 = c2136f4;
        c2136f4.setId(R.id.edit_home_screen);
        this.f24166d1.setText(R.string.edit_home_screen);
        this.f24166d1.setIcon(R.drawable.ic_rearrange_apps);
        final int i8 = 2;
        this.f24166d1.setOnClickListener(new View.OnClickListener(this) { // from class: t3.a

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ SharedPreferencesOnSharedPreferenceChangeListenerC2135e f24119l;

            {
                this.f24119l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q b2;
                switch (i8) {
                    case 0:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.f24119l;
                        Launcher launcher2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24154Q0;
                        try {
                            FrameLayout frameLayout = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24156S0;
                            if (frameLayout instanceof BubbleTextView) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(((BubbleTextView) frameLayout).getComponentName());
                                Object tag = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24156S0.getTag();
                                if ((tag instanceof AbstractC1584i1) && ((AbstractC1584i1) tag).f18356A != null) {
                                    b2 = ((AbstractC1584i1) tag).f18356A;
                                } else {
                                    b2 = q.b();
                                }
                                launcher2.startApplicationDetailsActivity(unflattenFromString, b2);
                            }
                            l lVar = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24181v1;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.removeCallbacks(lVar);
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.postDelayed(lVar, 689L);
                            return;
                        } catch (Throwable unused) {
                            Toast.makeText(launcher2, R.string.activity_not_found, 0).show();
                            return;
                        }
                    case 1:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e2 = this.f24119l;
                        k0 k0Var = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24155R0;
                        Launcher launcher3 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24154Q0;
                        try {
                            FrameLayout frameLayout2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24156S0;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.m0();
                            if (frameLayout2 instanceof BubbleTextView) {
                                String componentName = ((BubbleTextView) frameLayout2).getComponentName();
                                ArrayList e = k0Var.e("list_hidden_apps");
                                if (!e.contains(componentName)) {
                                    e.add(componentName);
                                    k0Var.j("list_hidden_apps", e);
                                    Intent intent = new Intent("com.luutinhit.launcherios.ACTION_HIDDEN_APPS_IN_WORKSPACE");
                                    intent.putExtra("HIDDEN_APPS_UPDATED", new String[0]);
                                    intent.putExtra("HIDDEN_APPS_REMOVED", new String[]{componentName});
                                    intent.setPackage(launcher3.getPackageName());
                                    launcher3.sendBroadcast(intent);
                                    Toast.makeText(launcher3, R.string.app_hidden_from_workspace, 0).show();
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th.getMessage();
                            return;
                        }
                    case 2:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e3 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e3.m0();
                        InterfaceC2134d interfaceC2134d = sharedPreferencesOnSharedPreferenceChangeListenerC2135e3.f24184z1;
                        if (interfaceC2134d != null) {
                            interfaceC2134d.onShakingAllApps();
                            return;
                        }
                        return;
                    case 3:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e4 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.getClass();
                        try {
                            FrameLayout frameLayout3 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24156S0;
                            if (frameLayout3 instanceof BubbleTextView) {
                                String componentName2 = ((BubbleTextView) frameLayout3).getComponentName();
                                boolean isEmpty = TextUtils.isEmpty(sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24155R0.f("protected_apps_password"));
                                Launcher launcher4 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24154Q0;
                                if (isEmpty) {
                                    sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.m0();
                                    Toast.makeText(launcher4, R.string.protect_apps_setup_password_prompt, 1).show();
                                    Intent intent2 = new Intent(launcher4, (Class<?>) ProtectAppsActivity.class);
                                    intent2.addFlags(268435456);
                                    launcher4.startActivity(intent2);
                                } else {
                                    y.f(launcher4, new m(sharedPreferencesOnSharedPreferenceChangeListenerC2135e4, componentName2));
                                }
                            } else {
                                sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.m0();
                            }
                            return;
                        } catch (Throwable th2) {
                            th2.getMessage();
                            return;
                        }
                    default:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e5 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.getClass();
                        try {
                            FrameLayout frameLayout4 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.f24156S0;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.m0();
                            if (frameLayout4 != null) {
                                Object tag2 = frameLayout4.getTag();
                                Objects.toString(tag2);
                                if (!(tag2 instanceof W2) && !(tag2 instanceof C1558c) && !(tag2 instanceof C1557b2)) {
                                    return;
                                }
                                Pair<ComponentName, Integer> appInfoFlags = Launcher.getAppInfoFlags(tag2);
                                Launcher launcher5 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.f24154Q0;
                                if (appInfoFlags == null && ((tag2 instanceof W2) || (tag2 instanceof C1557b2))) {
                                    AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) tag2;
                                    int i72 = abstractC1584i1.f18358l;
                                    if (i72 == 1 || i72 == 4 || i72 == 5) {
                                        DeleteDropTarget.A(launcher5, abstractC1584i1, frameLayout4);
                                        return;
                                    }
                                    return;
                                }
                                if (appInfoFlags != null) {
                                    if (tag2 instanceof W2) {
                                        launcher5.startApplicationUninstallActivity((ComponentName) appInfoFlags.first, ((Integer) appInfoFlags.second).intValue(), ((W2) tag2).f18356A);
                                        return;
                                    } else {
                                        if (tag2 instanceof C1558c) {
                                            launcher5.startApplicationUninstallActivity((ComponentName) appInfoFlags.first, ((Integer) appInfoFlags.second).intValue(), ((C1558c) tag2).f18356A);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th3) {
                            th3.getMessage();
                            return;
                        }
                }
            }
        });
        addView(this.f24166d1, 2, layoutParams);
        C2136f c2136f5 = new C2136f(launcher, this.f24162Z0, false);
        this.f24168f1 = c2136f5;
        c2136f5.setId(R.id.about_shortcut);
        this.f24168f1.setText(R.string.protect_app);
        this.f24168f1.setIcon(R.drawable.ic_lock_path);
        final int i9 = 3;
        this.f24168f1.setOnClickListener(new View.OnClickListener(this) { // from class: t3.a

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ SharedPreferencesOnSharedPreferenceChangeListenerC2135e f24119l;

            {
                this.f24119l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q b2;
                switch (i9) {
                    case 0:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.f24119l;
                        Launcher launcher2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24154Q0;
                        try {
                            FrameLayout frameLayout = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24156S0;
                            if (frameLayout instanceof BubbleTextView) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(((BubbleTextView) frameLayout).getComponentName());
                                Object tag = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24156S0.getTag();
                                if ((tag instanceof AbstractC1584i1) && ((AbstractC1584i1) tag).f18356A != null) {
                                    b2 = ((AbstractC1584i1) tag).f18356A;
                                } else {
                                    b2 = q.b();
                                }
                                launcher2.startApplicationDetailsActivity(unflattenFromString, b2);
                            }
                            l lVar = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24181v1;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.removeCallbacks(lVar);
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.postDelayed(lVar, 689L);
                            return;
                        } catch (Throwable unused) {
                            Toast.makeText(launcher2, R.string.activity_not_found, 0).show();
                            return;
                        }
                    case 1:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e2 = this.f24119l;
                        k0 k0Var = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24155R0;
                        Launcher launcher3 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24154Q0;
                        try {
                            FrameLayout frameLayout2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24156S0;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.m0();
                            if (frameLayout2 instanceof BubbleTextView) {
                                String componentName = ((BubbleTextView) frameLayout2).getComponentName();
                                ArrayList e = k0Var.e("list_hidden_apps");
                                if (!e.contains(componentName)) {
                                    e.add(componentName);
                                    k0Var.j("list_hidden_apps", e);
                                    Intent intent = new Intent("com.luutinhit.launcherios.ACTION_HIDDEN_APPS_IN_WORKSPACE");
                                    intent.putExtra("HIDDEN_APPS_UPDATED", new String[0]);
                                    intent.putExtra("HIDDEN_APPS_REMOVED", new String[]{componentName});
                                    intent.setPackage(launcher3.getPackageName());
                                    launcher3.sendBroadcast(intent);
                                    Toast.makeText(launcher3, R.string.app_hidden_from_workspace, 0).show();
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th.getMessage();
                            return;
                        }
                    case 2:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e3 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e3.m0();
                        InterfaceC2134d interfaceC2134d = sharedPreferencesOnSharedPreferenceChangeListenerC2135e3.f24184z1;
                        if (interfaceC2134d != null) {
                            interfaceC2134d.onShakingAllApps();
                            return;
                        }
                        return;
                    case 3:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e4 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.getClass();
                        try {
                            FrameLayout frameLayout3 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24156S0;
                            if (frameLayout3 instanceof BubbleTextView) {
                                String componentName2 = ((BubbleTextView) frameLayout3).getComponentName();
                                boolean isEmpty = TextUtils.isEmpty(sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24155R0.f("protected_apps_password"));
                                Launcher launcher4 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24154Q0;
                                if (isEmpty) {
                                    sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.m0();
                                    Toast.makeText(launcher4, R.string.protect_apps_setup_password_prompt, 1).show();
                                    Intent intent2 = new Intent(launcher4, (Class<?>) ProtectAppsActivity.class);
                                    intent2.addFlags(268435456);
                                    launcher4.startActivity(intent2);
                                } else {
                                    y.f(launcher4, new m(sharedPreferencesOnSharedPreferenceChangeListenerC2135e4, componentName2));
                                }
                            } else {
                                sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.m0();
                            }
                            return;
                        } catch (Throwable th2) {
                            th2.getMessage();
                            return;
                        }
                    default:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e5 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.getClass();
                        try {
                            FrameLayout frameLayout4 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.f24156S0;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.m0();
                            if (frameLayout4 != null) {
                                Object tag2 = frameLayout4.getTag();
                                Objects.toString(tag2);
                                if (!(tag2 instanceof W2) && !(tag2 instanceof C1558c) && !(tag2 instanceof C1557b2)) {
                                    return;
                                }
                                Pair<ComponentName, Integer> appInfoFlags = Launcher.getAppInfoFlags(tag2);
                                Launcher launcher5 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.f24154Q0;
                                if (appInfoFlags == null && ((tag2 instanceof W2) || (tag2 instanceof C1557b2))) {
                                    AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) tag2;
                                    int i72 = abstractC1584i1.f18358l;
                                    if (i72 == 1 || i72 == 4 || i72 == 5) {
                                        DeleteDropTarget.A(launcher5, abstractC1584i1, frameLayout4);
                                        return;
                                    }
                                    return;
                                }
                                if (appInfoFlags != null) {
                                    if (tag2 instanceof W2) {
                                        launcher5.startApplicationUninstallActivity((ComponentName) appInfoFlags.first, ((Integer) appInfoFlags.second).intValue(), ((W2) tag2).f18356A);
                                        return;
                                    } else {
                                        if (tag2 instanceof C1558c) {
                                            launcher5.startApplicationUninstallActivity((ComponentName) appInfoFlags.first, ((Integer) appInfoFlags.second).intValue(), ((C1558c) tag2).f18356A);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th3) {
                            th3.getMessage();
                            return;
                        }
                }
            }
        });
        addView(this.f24168f1, 3, layoutParams);
        this.f24158V0 = launcher.getDeviceProfile().f();
        this.f24159W0 = launcher.getDeviceProfile().e();
        int i10 = launcher.getDeviceProfile().f17776G;
        this.f24157T0 = i10;
        this.U0 = i10 / 6;
        C2136f c2136f6 = new C2136f(launcher, this.f24162Z0, true);
        this.h1 = c2136f6;
        c2136f6.setId(R.id.delete_app);
        this.h1.setText(R.string.delete_app);
        this.h1.setIcon(R.drawable.ic_trash);
        final int i11 = 4;
        this.h1.setOnClickListener(new View.OnClickListener(this) { // from class: t3.a

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ SharedPreferencesOnSharedPreferenceChangeListenerC2135e f24119l;

            {
                this.f24119l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q b2;
                switch (i11) {
                    case 0:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.f24119l;
                        Launcher launcher2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24154Q0;
                        try {
                            FrameLayout frameLayout = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24156S0;
                            if (frameLayout instanceof BubbleTextView) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(((BubbleTextView) frameLayout).getComponentName());
                                Object tag = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24156S0.getTag();
                                if ((tag instanceof AbstractC1584i1) && ((AbstractC1584i1) tag).f18356A != null) {
                                    b2 = ((AbstractC1584i1) tag).f18356A;
                                } else {
                                    b2 = q.b();
                                }
                                launcher2.startApplicationDetailsActivity(unflattenFromString, b2);
                            }
                            l lVar = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24181v1;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.removeCallbacks(lVar);
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.postDelayed(lVar, 689L);
                            return;
                        } catch (Throwable unused) {
                            Toast.makeText(launcher2, R.string.activity_not_found, 0).show();
                            return;
                        }
                    case 1:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e2 = this.f24119l;
                        k0 k0Var = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24155R0;
                        Launcher launcher3 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24154Q0;
                        try {
                            FrameLayout frameLayout2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24156S0;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.m0();
                            if (frameLayout2 instanceof BubbleTextView) {
                                String componentName = ((BubbleTextView) frameLayout2).getComponentName();
                                ArrayList e = k0Var.e("list_hidden_apps");
                                if (!e.contains(componentName)) {
                                    e.add(componentName);
                                    k0Var.j("list_hidden_apps", e);
                                    Intent intent = new Intent("com.luutinhit.launcherios.ACTION_HIDDEN_APPS_IN_WORKSPACE");
                                    intent.putExtra("HIDDEN_APPS_UPDATED", new String[0]);
                                    intent.putExtra("HIDDEN_APPS_REMOVED", new String[]{componentName});
                                    intent.setPackage(launcher3.getPackageName());
                                    launcher3.sendBroadcast(intent);
                                    Toast.makeText(launcher3, R.string.app_hidden_from_workspace, 0).show();
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th.getMessage();
                            return;
                        }
                    case 2:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e3 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e3.m0();
                        InterfaceC2134d interfaceC2134d = sharedPreferencesOnSharedPreferenceChangeListenerC2135e3.f24184z1;
                        if (interfaceC2134d != null) {
                            interfaceC2134d.onShakingAllApps();
                            return;
                        }
                        return;
                    case 3:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e4 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.getClass();
                        try {
                            FrameLayout frameLayout3 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24156S0;
                            if (frameLayout3 instanceof BubbleTextView) {
                                String componentName2 = ((BubbleTextView) frameLayout3).getComponentName();
                                boolean isEmpty = TextUtils.isEmpty(sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24155R0.f("protected_apps_password"));
                                Launcher launcher4 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.f24154Q0;
                                if (isEmpty) {
                                    sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.m0();
                                    Toast.makeText(launcher4, R.string.protect_apps_setup_password_prompt, 1).show();
                                    Intent intent2 = new Intent(launcher4, (Class<?>) ProtectAppsActivity.class);
                                    intent2.addFlags(268435456);
                                    launcher4.startActivity(intent2);
                                } else {
                                    y.f(launcher4, new m(sharedPreferencesOnSharedPreferenceChangeListenerC2135e4, componentName2));
                                }
                            } else {
                                sharedPreferencesOnSharedPreferenceChangeListenerC2135e4.m0();
                            }
                            return;
                        } catch (Throwable th2) {
                            th2.getMessage();
                            return;
                        }
                    default:
                        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e5 = this.f24119l;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.getClass();
                        try {
                            FrameLayout frameLayout4 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.f24156S0;
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.m0();
                            if (frameLayout4 != null) {
                                Object tag2 = frameLayout4.getTag();
                                Objects.toString(tag2);
                                if (!(tag2 instanceof W2) && !(tag2 instanceof C1558c) && !(tag2 instanceof C1557b2)) {
                                    return;
                                }
                                Pair<ComponentName, Integer> appInfoFlags = Launcher.getAppInfoFlags(tag2);
                                Launcher launcher5 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e5.f24154Q0;
                                if (appInfoFlags == null && ((tag2 instanceof W2) || (tag2 instanceof C1557b2))) {
                                    AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) tag2;
                                    int i72 = abstractC1584i1.f18358l;
                                    if (i72 == 1 || i72 == 4 || i72 == 5) {
                                        DeleteDropTarget.A(launcher5, abstractC1584i1, frameLayout4);
                                        return;
                                    }
                                    return;
                                }
                                if (appInfoFlags != null) {
                                    if (tag2 instanceof W2) {
                                        launcher5.startApplicationUninstallActivity((ComponentName) appInfoFlags.first, ((Integer) appInfoFlags.second).intValue(), ((W2) tag2).f18356A);
                                        return;
                                    } else {
                                        if (tag2 instanceof C1558c) {
                                            launcher5.startApplicationUninstallActivity((ComponentName) appInfoFlags.first, ((Integer) appInfoFlags.second).intValue(), ((C1558c) tag2).f18356A);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th3) {
                            th3.getMessage();
                            return;
                        }
                }
            }
        });
        addView(this.h1, 4, layoutParams);
    }

    public final void j0() {
        float h6;
        int i6;
        int i7;
        k0 k0Var = this.f24155R0;
        if (k0Var != null) {
            this.f24162Z0 = k0Var.b("dark_mode");
        } else {
            Launcher launcher = this.f24154Q0;
            if (launcher != null) {
                this.f24162Z0 = launcher.isDarkMode;
            }
        }
        Launcher launcher2 = this.f24154Q0;
        if (launcher2 != null && launcher2.getDeviceProfile() != null) {
            h6 = this.f24154Q0.getDeviceProfile().f17800c;
        } else {
            h6 = C1555b0.h(getContext());
        }
        this.f24161Y0 = h6;
        if (Launcher.isUseLiquidGlass) {
            setFollowGlobalGlassStyleWhenIgnored(true);
            setGlassEnabled(true);
            setCornerRadius(this.f24161Y0);
            setBackdropManager(null);
            setBackground(null);
            setElevation(0.0f);
            L();
        } else {
            setGlassEnabled(false);
            setCornerRadius(this.f24161Y0);
            if (this.f24176q1 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.f24176q1 = gradientDrawable;
                gradientDrawable.setShape(0);
            }
            this.f24176q1.setCornerRadius(this.f24161Y0);
            GradientDrawable gradientDrawable2 = this.f24176q1;
            if (this.f24162Z0) {
                i6 = -1726211044;
            } else {
                i6 = -1713447202;
            }
            gradientDrawable2.setColor(i6);
            if (this.f24162Z0) {
                i7 = 654311423;
            } else {
                i7 = 369098752;
            }
            this.f24176q1.setStroke(Math.max(1, Math.round(getResources().getDisplayMetrics().density * 0.5f)), i7);
            setBackground(this.f24176q1);
            setElevation(0.0f);
        }
        C2136f c2136f = this.f24169g1;
        if (c2136f != null) {
            c2136f.setDarkMode(this.f24162Z0);
        }
        C2136f c2136f2 = this.f24167e1;
        if (c2136f2 != null) {
            c2136f2.setDarkMode(this.f24162Z0);
        }
        C2136f c2136f3 = this.f24168f1;
        if (c2136f3 != null) {
            c2136f3.setDarkMode(this.f24162Z0);
        }
        C2136f c2136f4 = this.f24166d1;
        if (c2136f4 != null) {
            c2136f4.setDarkMode(this.f24162Z0);
        }
        C2136f c2136f5 = this.h1;
        if (c2136f5 != null) {
            c2136f5.setDarkMode(this.f24162Z0);
        }
        invalidate();
    }

    public final void k0() {
        DragLayer dragLayer;
        Folder folder = null;
        setLiveBackdropSource(null);
        q();
        if (getBackdropManager() != null) {
            setBackdropManager(null);
        }
        Bitmap bitmap = this.f24177r1;
        this.f24177r1 = null;
        setBackdropBitmap(null);
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        Launcher launcher = this.f24154Q0;
        if (launcher != null && (dragLayer = launcher.getDragLayer()) != null && dragLayer.isBackdropTarget(this)) {
            dragLayer.setFolderBackdropFrozen(false);
            if (launcher.getWorkspace() != null) {
                folder = launcher.getWorkspace().getOpenFolder();
            }
            if (folder != null && folder.isAttachedToWindow()) {
                folder.a0();
            }
            if (dragLayer.isBackdropTarget(this)) {
                dragLayer.setOverlayBackdropCapture(this, null, true, false, null);
            }
        }
    }

    public final void l0() {
        try {
            removeCallbacks(this.f24181v1);
            this.w1++;
            this.f24180u1.removeCallbacksAndMessages(null);
            C2133c c2133c = this.f24178s1;
            if (c2133c != null) {
                c2133c.e();
            }
            k0();
            FrameLayout frameLayout = this.f24156S0;
            this.f24156S0 = null;
            if (frameLayout instanceof C1553a2) {
                ((C1553a2) frameLayout).h(true);
            }
            r0();
            Launcher launcher = this.f24154Q0;
            if (launcher != null && launcher.getDragLayer() != null && getParent() == launcher.getDragLayer()) {
                launcher.getDragLayer().removeView(this);
            }
            this.f24153P0 = false;
            if (launcher != null) {
                launcher.onFloatingMenuClosed();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void m0() {
        FrameLayout frameLayout;
        try {
            removeCallbacks(this.f24181v1);
            if (this.f24153P0 || getParent() != null) {
                Launcher launcher = this.f24154Q0;
                if (launcher != null && launcher.getDragLayer() != null) {
                    launcher.getDragLayer().getLocationOnScreen(this.f24174o1);
                }
                InterfaceC2134d interfaceC2134d = this.f24184z1;
                C2133c c2133c = this.f24178s1;
                if (interfaceC2134d != null && (frameLayout = this.f24156S0) != null && !c2133c.f24137l) {
                    interfaceC2134d.onCloseFloatingMenu(frameLayout);
                }
                c2133c.a();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void n0(int i6, int i7, FrameLayout frameLayout) {
        boolean z5;
        int i8;
        int i9;
        int i10;
        o oVar;
        this.f24171k1 = i6;
        this.f24172l1 = i7;
        j0();
        if (this.f24154Q0 != null) {
            boolean f6 = P.f();
            DragLayer dragLayer = this.f24154Q0.getDragLayer();
            int i11 = Build.VERSION.SDK_INT;
            Bitmap bitmap = null;
            if (i11 >= 31 && dragLayer != null) {
                if (i11 >= 33 && f6) {
                    oVar = this.f24182x1;
                } else {
                    oVar = null;
                }
                dragLayer.setOverlayBackdropCapture(this, frameLayout, false, true, oVar);
                dragLayer = dragLayer;
                this.f24154Q0.syncFloatingBlurWithDragLayer();
            }
            if (Launcher.isUseLiquidGlass) {
                if (!f6) {
                    setLiveBackdropSource(null);
                    if (this.f24154Q0.getLiquidGlassBackdropManager() != null) {
                        setBackdropManager(this.f24154Q0.getLiquidGlassBackdropManager());
                        return;
                    }
                    return;
                }
                if (dragLayer != null) {
                    dragLayer.getLocationOnScreen(this.f24174o1);
                }
                setBackdropManager(null);
                if (this.f24177r1 == null) {
                    Bitmap blurGlassWallpaper = this.f24154Q0.getBlurGlassWallpaper();
                    if (blurGlassWallpaper == null || blurGlassWallpaper.isRecycled()) {
                        if (this.f24154Q0.getBlurWallpaperProvider() != null) {
                            bitmap = this.f24154Q0.getBlurWallpaperProvider().g;
                        }
                        blurGlassWallpaper = bitmap;
                    }
                    if (blurGlassWallpaper != null && !blurGlassWallpaper.isRecycled()) {
                        int i12 = 0;
                        if (dragLayer != null && dragLayer.getWidth() > 0 && dragLayer.getHeight() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            i8 = this.f24174o1[0];
                        } else if (this.f24154Q0.getBlurWallpaperProvider() != null) {
                            i8 = this.f24154Q0.getBlurWallpaperProvider().f22320l;
                        } else {
                            i8 = 0;
                        }
                        if (z5) {
                            i9 = this.f24174o1[1];
                        } else if (this.f24154Q0.getBlurWallpaperProvider() != null) {
                            i9 = this.f24154Q0.getBlurWallpaperProvider().f22321m;
                        } else {
                            i9 = 0;
                        }
                        if (z5) {
                            i10 = dragLayer.getWidth();
                        } else if (this.f24154Q0.getBlurWallpaperProvider() != null) {
                            i10 = this.f24154Q0.getBlurWallpaperProvider().m();
                        } else {
                            i10 = 0;
                        }
                        if (z5) {
                            i12 = dragLayer.getHeight();
                        } else if (this.f24154Q0.getBlurWallpaperProvider() != null) {
                            i12 = this.f24154Q0.getBlurWallpaperProvider().l();
                        }
                        R(blurGlassWallpaper, i8, i9, false, i10, i12);
                    }
                }
                if (i11 >= 33) {
                    setLiveBackdropSource(this.f24183y1);
                }
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        k0 k0Var = this.f24155R0;
        if (k0Var != null && !this.f24163a1) {
            k0Var.k(this);
            this.f24163a1 = true;
        }
        j0();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f24181v1);
        this.w1++;
        this.f24180u1.removeCallbacksAndMessages(null);
        C2133c c2133c = this.f24178s1;
        if (c2133c != null) {
            c2133c.h();
            c2133c.f();
            c2133c.j(false);
            c2133c.i();
        }
        k0();
        k0 k0Var = this.f24155R0;
        if (k0Var != null && this.f24163a1) {
            k0Var.l(this);
            this.f24163a1 = false;
        }
        super.onDetachedFromWindow();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                childAt.layout(paddingLeft, paddingTop, measuredWidth + paddingLeft, measuredHeight);
                paddingTop = measuredHeight;
            }
        }
        Z(z5);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        int makeMeasureSpec;
        int size = View.MeasureSpec.getSize(i6);
        int mode = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i7);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - paddingLeft) - paddingRight), 1073741824);
        int i9 = paddingTop + paddingBottom;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams == null || (i8 = layoutParams.height) <= 0) {
                    i8 = 0;
                }
                if (i8 > 0) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                } else {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i9), Integer.MIN_VALUE);
                }
                childAt.measure(makeMeasureSpec2, makeMeasureSpec);
                i9 = childAt.getMeasuredHeight() + i9;
            }
        }
        if (mode != 1073741824) {
            size = View.resolveSize(size, i6);
        }
        if (mode2 != 1073741824) {
            size2 = View.resolveSize(i9, i7);
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str != null && str.equals("dark_mode") && this.f24155R0 != null) {
            j0();
        }
    }

    public final void p0(FrameLayout frameLayout) {
        Launcher launcher;
        removeCallbacks(this.f24181v1);
        this.w1++;
        this.f24180u1.removeCallbacksAndMessages(null);
        C2133c c2133c = this.f24178s1;
        if (c2133c != null) {
            c2133c.e();
        }
        if (getParent() != null && (launcher = this.f24154Q0) != null && launcher.getDragLayer() != null) {
            try {
                launcher.getDragLayer().removeView(this);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        this.f24153P0 = false;
        FrameLayout frameLayout2 = this.f24156S0;
        if (frameLayout2 != null && frameLayout2 != frameLayout) {
            if (frameLayout2 instanceof BubbleTextView) {
                ((BubbleTextView) frameLayout2).p0();
            } else if (frameLayout2 instanceof C1553a2) {
                C1553a2 c1553a2 = (C1553a2) frameLayout2;
                c1553a2.a();
                c1553a2.h(true);
            }
        }
        r0();
    }

    public final void q0(C2136f c2136f, int i6) {
        c2136f.setAlpha(1.0f);
        c2136f.setTranslationY(0.0f);
        c2136f.setDarkMode(this.f24162Z0);
        addView(c2136f, i6, this.f24165c1);
    }

    public final void r0() {
        try {
            removeAllViews();
            C2136f c2136f = this.f24170i1;
            if (c2136f != null) {
                c2136f.setOnClickListener(null);
            }
            for (C2136f c2136f2 : this.j1) {
                if (c2136f2 != null) {
                    c2136f2.setOnClickListener(null);
                    c2136f2.f24185k.setImageDrawable(null);
                }
            }
            C2136f c2136f3 = this.f24169g1;
            if (c2136f3 != null && this.f24167e1 != null && this.f24166d1 != null && this.f24168f1 != null && this.h1 != null) {
                q0(c2136f3, 0);
                q0(this.f24167e1, 1);
                q0(this.f24166d1, 2);
                q0(this.f24168f1, 3);
                q0(this.h1, 4);
                return;
            }
            i0();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void s0(BubbleTextView bubbleTextView) {
        int i6;
        float f6;
        int i7;
        boolean z5;
        CharSequence shortLabel;
        Launcher launcher = this.f24154Q0;
        if (launcher != null && launcher.getDragLayer() != null) {
            try {
                p0(bubbleTextView);
                ArrayList o02 = o0(bubbleTextView.getShortcutInfoList());
                DragLayer.LayoutParams layoutParams = (DragLayer.LayoutParams) getLayoutParams();
                boolean isEmpty = o02.isEmpty();
                int i8 = 5;
                if (!isEmpty) {
                    i8 = 5 + o02.size();
                }
                int dimensionPixelSize = (i8 * getResources().getDimensionPixelSize(R.dimen.shortcut_info_item_height)) - 1;
                ((FrameLayout.LayoutParams) layoutParams).height = dimensionPixelSize;
                setLayoutParams(layoutParams);
                this.f24156S0 = bubbleTextView;
                int[] locationIcon = bubbleTextView.getLocationIcon();
                int i9 = locationIcon[0];
                int i10 = locationIcon[1];
                int i11 = this.f24158V0 / 2;
                int i12 = this.f24160X0;
                if (i9 < i11) {
                    if (i10 < this.f24159W0 / 2) {
                        int i13 = this.f24157T0;
                        i7 = i10 + i13 + this.U0;
                        setPivotX(i13 / 2.0f);
                        setPivotY(0.0f);
                        i6 = i9;
                        z5 = true;
                    } else {
                        i7 = (i10 - dimensionPixelSize) - this.U0;
                        setPivotX(this.f24157T0 / 2.0f);
                        setPivotY(dimensionPixelSize);
                        i6 = i9;
                        z5 = false;
                    }
                    f6 = 2.0f;
                } else {
                    int i14 = this.f24157T0;
                    i6 = (i9 - i12) + i14;
                    f6 = 2.0f;
                    if (i10 < this.f24159W0 / 2) {
                        i7 = i10 + i14 + this.U0;
                        setPivotX(i12 - (i14 / 2.0f));
                        setPivotY(0.0f);
                        z5 = true;
                    } else {
                        i7 = (i10 - dimensionPixelSize) - this.U0;
                        setPivotX(i12 - (i14 / 2.0f));
                        setPivotY(dimensionPixelSize);
                        z5 = false;
                    }
                }
                this.m1 = z5;
                if (Math.abs((i9 + (this.f24157T0 / 2)) - (this.f24158V0 / 2)) < 3) {
                    i6 = (this.f24158V0 - i12) / 2;
                    setPivotX(i12 / f6);
                }
                int max = Math.max(0, (this.f24159W0 - dimensionPixelSize) - this.U0);
                layoutParams.f16728b = Math.max(0, Math.min(i6, Math.max(0, this.f24158V0 - i12)));
                layoutParams.f16729c = Math.max(0, Math.min(i7, max));
                setLayoutParams(layoutParams);
                try {
                    launcher.getDragLayer().addView(this, layoutParams);
                    this.f24153P0 = true;
                } catch (Throwable th) {
                    th.getMessage();
                }
                if (f3.e && !isEmpty) {
                    o02.size();
                    int i15 = this.w1 + 1;
                    this.w1 = i15;
                    for (int i16 = 0; i16 < o02.size(); i16++) {
                        ShortcutInfo b2 = Q.a.b(o02.get(i16));
                        C2136f[] c2136fArr = this.j1;
                        C2136f c2136f = c2136fArr[i16];
                        if (c2136f == null) {
                            c2136f = new C2136f(launcher, this.f24162Z0, false);
                            c2136fArr[i16] = c2136f;
                        } else {
                            c2136f.a(this.f24162Z0);
                        }
                        shortLabel = b2.getShortLabel();
                        c2136f.setText(shortLabel);
                        c2136f.setOnClickListener(new w(16, this, b2));
                        ViewGroup.LayoutParams layoutParams2 = this.f24165c1;
                        if (z5) {
                            addView(c2136f, 0, layoutParams2);
                        } else {
                            addView(c2136f, layoutParams2);
                        }
                        this.f24180u1.post(new i(this, i15, b2, c2136f, 2));
                    }
                }
                n0(layoutParams.f16728b, layoutParams.f16729c, bubbleTextView);
                this.f24178s1.b(this.m1);
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
    }

    public void setOnListenerFloatingMenu(InterfaceC2134d interfaceC2134d) {
        this.f24184z1 = interfaceC2134d;
    }

    @Override // m3.InterfaceC1961i
    public void setSuppressDrawForCapture(boolean z5) {
        this.f24175p1 = z5;
    }

    public final void t0(C1553a2 c1553a2) {
        int i6;
        Launcher launcher = this.f24154Q0;
        if (launcher != null && launcher.getDragLayer() != null) {
            try {
                p0(c1553a2);
                removeView(this.f24169g1);
                removeView(this.f24167e1);
                removeView(this.f24168f1);
                C2136f c2136f = this.f24170i1;
                if (c2136f == null) {
                    C2136f c2136f2 = new C2136f(launcher, this.f24162Z0, false);
                    this.f24170i1 = c2136f2;
                    c2136f2.setText(R.string.edit);
                    this.f24170i1.setIcon(R.drawable.ic_widget_background);
                } else {
                    c2136f.setAlpha(1.0f);
                    this.f24170i1.setTranslationY(0.0f);
                    this.f24170i1.setDarkMode(this.f24162Z0);
                }
                this.f24170i1.setOnClickListener(new w(15, this, c1553a2));
                addView(this.f24170i1, 0, this.f24165c1);
                c1553a2.h(false);
                this.f24156S0 = c1553a2;
                int dimensionPixelSize = (getResources().getDimensionPixelSize(R.dimen.shortcut_info_item_height) * 3) - 1;
                DragLayer.LayoutParams layoutParams = (DragLayer.LayoutParams) getLayoutParams();
                ((FrameLayout.LayoutParams) layoutParams).height = dimensionPixelSize;
                setLayoutParams(layoutParams);
                int[] locationWidget = c1553a2.getLocationWidget();
                int i7 = locationWidget[0];
                int i8 = locationWidget[1];
                int width = c1553a2.getWidth();
                int height = c1553a2.getHeight() - c1553a2.f17572u;
                int i9 = this.f24158V0 / 2;
                int i10 = this.f24160X0;
                if (i7 < i9) {
                    if (i8 < this.f24159W0 / 2) {
                        i6 = i8 + height + this.U0;
                        setPivotX(width / 2.0f);
                        setPivotY(0.0f);
                        this.m1 = true;
                    } else {
                        i6 = (i8 - dimensionPixelSize) - this.U0;
                        setPivotX(width / 2.0f);
                        setPivotY(dimensionPixelSize);
                        this.m1 = false;
                    }
                } else {
                    i7 = (i7 - i10) + width;
                    if (i8 < this.f24159W0 / 2) {
                        i6 = i8 + height + this.U0;
                        setPivotX(i10 - (width / 2.0f));
                        setPivotY(0.0f);
                        this.m1 = true;
                    } else {
                        i6 = (i8 - dimensionPixelSize) - this.U0;
                        setPivotX(i10 - (width / 2.0f));
                        setPivotY(dimensionPixelSize);
                        this.m1 = false;
                    }
                }
                int max = Math.max(0, (this.f24159W0 - dimensionPixelSize) - this.U0);
                layoutParams.f16728b = Math.max(0, Math.min(i7, Math.max(0, this.f24158V0 - i10)));
                layoutParams.f16729c = Math.max(0, Math.min(i6, max));
                setLayoutParams(layoutParams);
                try {
                    launcher.getDragLayer().addView(this, layoutParams);
                    this.f24153P0 = true;
                } catch (Throwable th) {
                    th.getMessage();
                }
                n0(layoutParams.f16728b, layoutParams.f16729c, c1553a2);
                this.f24178s1.b(this.m1);
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final boolean z() {
        return !B();
    }
}
