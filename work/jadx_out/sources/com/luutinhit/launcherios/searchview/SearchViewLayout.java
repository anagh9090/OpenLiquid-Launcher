package com.luutinhit.launcherios.searchview;

import A3.h;
import B3.s;
import E2.a;
import L3.b;
import L3.c;
import L3.e;
import L3.f;
import M3.k;
import android.app.Activity;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.ContactsContract;
import android.support.v4.media.session.i;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.l;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.InsertAbleConstraintLayout;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.Y0;
import com.luutinhit.launcher6.appslibrary.SearchBoxBackground;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcher6.util.overscroll.OverScrollLayout;
import com.luutinhit.launcherios.g;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import l3.InterfaceC1892e;
import m.R0;
import m3.C1957e;
import m3.t;
import r.C2040f;
import w3.M;
import w3.P;
import w3.j0;
import w3.k0;
import x3.InterfaceC2238f;

/* loaded from: classes.dex */
public class SearchViewLayout extends InsertAbleConstraintLayout implements View.OnClickListener, SharedPreferences.OnSharedPreferenceChangeListener, InterfaceC1892e {

    /* renamed from: U */
    public static final /* synthetic */ int f20334U = 0;

    /* renamed from: A */
    public final AppCompatImageView f20335A;

    /* renamed from: B */
    public final TextViewCustomFont f20336B;

    /* renamed from: C */
    public final RecyclerView f20337C;

    /* renamed from: D */
    public final ViewStub f20338D;

    /* renamed from: E */
    public LinearLayout f20339E;

    /* renamed from: F */
    public final OverScrollLayout f20340F;

    /* renamed from: G */
    public final NestedScrollView f20341G;

    /* renamed from: H */
    public boolean f20342H;

    /* renamed from: I */
    public float f20343I;

    /* renamed from: J */
    public t f20344J;

    /* renamed from: K */
    public k f20345K;

    /* renamed from: L */
    public e f20346L;

    /* renamed from: M */
    public final Handler f20347M;

    /* renamed from: N */
    public final InputMethodManager f20348N;

    /* renamed from: O */
    public AtomicReference f20349O;

    /* renamed from: P */
    public final h f20350P;

    /* renamed from: Q */
    public final c f20351Q;

    /* renamed from: R */
    public final c f20352R;

    /* renamed from: S */
    public final s f20353S;

    /* renamed from: T */
    public int f20354T;

    /* renamed from: k */
    public f f20355k;

    /* renamed from: l */
    public final int f20356l;

    /* renamed from: m */
    public final Context f20357m;

    /* renamed from: n */
    public final Launcher f20358n;

    /* renamed from: o */
    public final k0 f20359o;

    /* renamed from: p */
    public String f20360p;

    /* renamed from: q */
    public final EditText f20361q;

    /* renamed from: r */
    public final ConstraintLayout f20362r;

    /* renamed from: s */
    public final SearchBoxBackground f20363s;

    /* renamed from: t */
    public final TextViewCustomFont f20364t;

    /* renamed from: u */
    public final RecyclerView f20365u;

    /* renamed from: v */
    public M3.c f20366v;

    /* renamed from: w */
    public M3.h f20367w;

    /* renamed from: x */
    public b f20368x;

    /* renamed from: y */
    public final ArrayList f20369y;

    /* renamed from: z */
    public final AppCompatImageView f20370z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchViewLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        float f6;
        int i6 = 1;
        this.f20355k = f.f2066n;
        this.f20369y = new ArrayList();
        this.f20342H = false;
        R0.f fVar = new R0.f(11, this);
        this.f20350P = new h(10, this);
        this.f20351Q = new c(this, i6);
        this.f20352R = new c(this, 2);
        this.f20353S = new s(i6, this);
        this.f20354T = M.f24670x;
        this.f20357m = context;
        if (context instanceof Launcher) {
            Launcher launcher = (Launcher) context;
            this.f20358n = launcher;
            k0 tinyDB = launcher.getTinyDB();
            this.f20359o = tinyDB;
            tinyDB.k(this);
            this.f20348N = (InputMethodManager) context.getSystemService("input_method");
        }
        this.f20347M = new Handler(Looper.getMainLooper());
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            setImportantForAutofill(8);
        }
        LayoutInflater.from(context).inflate(R.layout.search_view, (ViewGroup) this, true);
        this.f20361q = (EditText) findViewById(R.id.et_search);
        this.f20370z = (AppCompatImageView) findViewById(R.id.action_voice);
        this.f20335A = (AppCompatImageView) findViewById(R.id.action_clear);
        this.f20362r = (ConstraintLayout) findViewById(R.id.search_box);
        this.f20363s = (SearchBoxBackground) findViewById(R.id.search_box_background);
        this.f20340F = (OverScrollLayout) findViewById(R.id.overscroll_layout);
        this.f20341G = (NestedScrollView) findViewById(R.id.scroll_view);
        this.f20336B = (TextViewCustomFont) findViewById(R.id.suggestion_text);
        this.f20337C = (RecyclerView) findViewById(R.id.suggestion_list);
        this.f20364t = (TextViewCustomFont) findViewById(R.id.contact_list_text);
        this.f20365u = (RecyclerView) findViewById(R.id.contact_list);
        this.f20338D = (ViewStub) findViewById(R.id.other_search_stub);
        Launcher launcher2 = this.f20358n;
        if (launcher2 != null && launcher2.getBlurWallpaperProvider() != null) {
            f6 = launcher2.getBlurWallpaperProvider().j();
        } else {
            f6 = 0.0f;
        }
        this.f20343I = f6;
        t tVar = this.f20344J;
        if (tVar != null) {
            tVar.e(f6);
        }
        this.f20337C.setItemAnimator(null);
        this.f20365u.setItemAnimator(null);
        a aVar = new a(context);
        aVar.f1084q = false;
        aVar.f1079l = 1;
        int l2 = i.l(context, R.color.white_68);
        aVar.f1080m = l2;
        Drawable R5 = i.R(aVar.f1078k);
        aVar.f1078k = R5;
        R5.setTint(l2);
        aVar.f1082o = com.bumptech.glide.e.E(70);
        this.f20365u.l(aVar);
        Launcher launcher3 = this.f20358n;
        if (launcher3 != null) {
            this.f20356l = launcher3.getDeviceProfile().f17774E;
            Y0 y02 = (Y0) this.f20362r.getLayoutParams();
            int i8 = this.f20356l;
            y02.setMargins(i8, i8, i8, 0);
            TextViewCustomFont textViewCustomFont = this.f20364t;
            int i9 = this.f20356l;
            textViewCustomFont.setPadding(i9, i9, i9, i9 / 2);
            TextViewCustomFont textViewCustomFont2 = this.f20336B;
            int i10 = this.f20356l;
            textViewCustomFont2.setPadding(i10, 0, i10, i10 / 2);
            RecyclerView recyclerView = this.f20337C;
            int i11 = this.f20356l / 2;
            recyclerView.setPadding(0, i11, 0, i11);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f20337C.getLayoutParams();
            int i12 = this.f20356l;
            layoutParams.setMargins(i12, 0, i12, 0);
            if (this.f20341G != null) {
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.search_height) + (this.f20356l * 2);
                NestedScrollView nestedScrollView = this.f20341G;
                nestedScrollView.setPadding(nestedScrollView.getPaddingLeft(), dimensionPixelSize, this.f20341G.getPaddingRight(), this.f20341G.getPaddingBottom());
            }
            if (Launcher.isUseLiquidGlass) {
                if (this.f20358n.getBlurWallpaperProvider() != null) {
                    this.f20358n.getBlurWallpaperProvider().b(this);
                }
                if (this.f20358n.getLiquidGlassBackdropManager() != null) {
                    this.f20363s.setBackdropManager(this.f20358n.getLiquidGlassBackdropManager());
                }
                if (i7 >= 33 && this.f20340F != null) {
                    this.f20363s.setLiveBackdropSource(fVar);
                    this.f20340F.setOnSourceInvalidatedListener(new L3.a(this));
                }
            }
            setDarkMode(this.f20358n.isDarkMode);
        }
        NestedScrollView nestedScrollView2 = this.f20341G;
        if (nestedScrollView2 != null) {
            nestedScrollView2.setOnScrollChangeListener(new L3.a(this));
        }
        OverScrollLayout overScrollLayout = this.f20340F;
        if (overScrollLayout != null) {
            overScrollLayout.setOnScrollChangedListener(new InterfaceC2238f() { // from class: L3.d
                @Override // x3.InterfaceC2238f
                public final void a(int i13, int i14, int i15, int i16) {
                    int i17 = SearchViewLayout.f20334U;
                    SearchViewLayout searchViewLayout = SearchViewLayout.this;
                    searchViewLayout.N(false);
                    if (i14 != i16 || i13 != i15) {
                        searchViewLayout.M(true);
                        Handler handler = searchViewLayout.f20347M;
                        if (handler != null) {
                            c cVar = searchViewLayout.f20351Q;
                            handler.removeCallbacks(cVar);
                            handler.postDelayed(cVar, 80L);
                        }
                    }
                }
            });
            this.f20340F.setOnOverScrollFinishListener(new L3.a(this));
        }
        findViewById(R.id.result_layout).setOnClickListener(this);
        this.f20370z.setOnClickListener(this);
        this.f20335A.setOnClickListener(this);
        G(true);
        this.f20361q.setOnEditorActionListener(new I3.h(this, 1));
        if (j0.x(context)) {
            M3.c cVar = new M3.c(context.getApplicationContext());
            this.f20366v = cVar;
            L3.a aVar2 = new L3.a(this);
            boolean z5 = cVar.g;
            if (!z5) {
                cVar.e = aVar2;
                ContentResolver contentResolver = cVar.f2126a;
                if (!cVar.f2130f && !z5) {
                    try {
                        Uri uri = ContactsContract.Contacts.CONTENT_URI;
                        M3.a aVar3 = cVar.f2129d;
                        contentResolver.registerContentObserver(uri, true, aVar3);
                        contentResolver.registerContentObserver(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, true, aVar3);
                        contentResolver.registerContentObserver(ContactsContract.Data.CONTENT_URI, true, aVar3);
                        contentResolver.registerContentObserver(ContactsContract.RawContacts.CONTENT_URI, true, aVar3);
                        cVar.f2130f = true;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                cVar.f2133j++;
                Handler handler = cVar.f2128c;
                h hVar = cVar.f2134k;
                handler.removeCallbacks(hVar);
                handler.postDelayed(hVar, 0L);
            }
        }
        C2040f c2040f = l.f4920k;
        int i13 = R0.f22464a;
        TypedArray obtainStyledAttributes = this.f20357m.obtainStyledAttributes(attributeSet, g.f20326y, 0, 0);
        if (obtainStyledAttributes.hasValue(0)) {
            setVoiceHintPrompt(obtainStyledAttributes.getString(0));
        }
        setFitsSystemWindows(true);
        obtainStyledAttributes.recycle();
    }

    public void setAdapter(ArrayList<C1558c> arrayList) {
        Editable editable;
        if (this.f20337C.getLayoutManager() == null) {
            this.f20337C.setLayoutManager(new GridLayoutManager(4));
        }
        if (this.f20345K == null) {
            k kVar = new k(this.f20357m, arrayList);
            this.f20345K = kVar;
            kVar.f2161s = new L3.a(this);
            kVar.f2162t = new L3.a(this);
            this.f20337C.setAdapter(kVar);
            return;
        }
        EditText editText = this.f20361q;
        if (editText != null) {
            editable = editText.getText();
        } else {
            editable = null;
        }
        this.f20345K.t(arrayList, editable);
    }

    private void setDarkModeForOtherSearch(boolean z5) {
        int i6;
        LinearLayout linearLayout = this.f20339E;
        if (linearLayout != null) {
            Context context = getContext();
            if (z5) {
                i6 = R.color.folder_color_dark;
            } else {
                i6 = R.color.white_30;
            }
            linearLayout.setBackgroundColor(i.l(context, i6));
        }
    }

    public static void w(SearchViewLayout searchViewLayout) {
        ViewStub viewStub;
        if (searchViewLayout.f20339E == null && (viewStub = searchViewLayout.f20338D) != null) {
            LinearLayout linearLayout = (LinearLayout) viewStub.inflate();
            searchViewLayout.f20339E = linearLayout;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
            int i6 = searchViewLayout.f20356l;
            layoutParams.setMargins(i6, i6, i6, i6);
            LinearLayout linearLayout2 = (LinearLayout) searchViewLayout.f20339E.findViewById(R.id.search_web);
            LinearLayout linearLayout3 = (LinearLayout) searchViewLayout.f20339E.findViewById(R.id.search_store);
            LinearLayout linearLayout4 = (LinearLayout) searchViewLayout.f20339E.findViewById(R.id.search_maps);
            if (linearLayout2 != null) {
                linearLayout2.setOnClickListener(searchViewLayout);
            }
            if (linearLayout3 != null) {
                linearLayout3.setOnClickListener(searchViewLayout);
            }
            if (linearLayout4 != null) {
                linearLayout4.setOnClickListener(searchViewLayout);
            }
            Launcher launcher = searchViewLayout.f20358n;
            if (launcher != null) {
                searchViewLayout.setDarkModeForOtherSearch(launcher.isDarkMode);
            }
        }
    }

    public static /* bridge */ /* synthetic */ void x(SearchViewLayout searchViewLayout, ArrayList arrayList) {
        searchViewLayout.setAdapter(arrayList);
    }

    public final void A() {
        if (this.f20368x != null && getViewTreeObserver().isAlive()) {
            getViewTreeObserver().removeOnPreDrawListener(this.f20368x);
        }
        this.f20368x = null;
    }

    public final void D() {
        C1957e c1957e;
        this.f20342H = false;
        OverScrollLayout overScrollLayout = this.f20340F;
        if (overScrollLayout != null) {
            overScrollLayout.setCaptureEnabled(false);
        }
        t tVar = this.f20344J;
        if (tVar != null) {
            Launcher launcher = this.f20358n;
            if (launcher != null) {
                c1957e = launcher.getLiquidGlassBackdropManager();
            } else {
                c1957e = null;
            }
            tVar.a(c1957e);
        }
        SearchBoxBackground searchBoxBackground = this.f20363s;
        if (searchBoxBackground != null && Build.VERSION.SDK_INT >= 33) {
            searchBoxBackground.invalidate();
        }
    }

    public final void F(boolean z5) {
        int i6;
        AppCompatImageView appCompatImageView = this.f20335A;
        if (z5) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        appCompatImageView.setVisibility(i6);
    }

    public final void G(boolean z5) {
        if (z5 && !this.f20357m.getPackageManager().queryIntentActivities(new Intent("android.speech.action.RECOGNIZE_SPEECH"), 0).isEmpty()) {
            this.f20370z.setVisibility(0);
        } else {
            this.f20370z.setVisibility(4);
        }
    }

    public final boolean H() {
        if (this.f20355k == f.f2064l) {
            return true;
        }
        return false;
    }

    public final void I(ArrayList arrayList) {
        HashSet hashSet;
        ComponentName componentName;
        ArrayList<C1558c> arrayList2 = this.f20369y;
        if (arrayList != null) {
            Editable editable = null;
            try {
                arrayList2.clear();
                k0 k0Var = this.f20359o;
                if (k0Var != null) {
                    hashSet = k0Var.d("list_protected_apps");
                } else {
                    hashSet = null;
                }
                if (hashSet != null && !hashSet.isEmpty()) {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        C1558c c1558c = (C1558c) obj;
                        if (c1558c != null && (componentName = c1558c.f17842E) != null && !hashSet.contains(componentName.flattenToString())) {
                            arrayList2.add(c1558c);
                        }
                    }
                } else {
                    arrayList2.addAll(arrayList);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
            EditText editText = this.f20361q;
            if (editText != null) {
                editable = editText.getText();
            }
            k kVar = this.f20345K;
            if (kVar == null) {
                setAdapter(arrayList2);
            } else {
                kVar.t(arrayList2, editable);
            }
            if (this.f20367w != null && editable != null && editable.length() > 0) {
                this.f20367w.f2153v.filter(editable.toString());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [L3.b] */
    public final void J() {
        f fVar;
        float f6;
        Editable editable;
        f fVar2 = this.f20355k;
        if (fVar2 != f.f2064l && fVar2 != (fVar = f.f2063k)) {
            if (this.f20354T != M.f24670x) {
                K();
            }
            Launcher launcher = this.f20358n;
            if (launcher != null && launcher.getBlurWallpaperProvider() != null) {
                f6 = launcher.getBlurWallpaperProvider().j();
            } else {
                f6 = 0.0f;
            }
            this.f20343I = f6;
            t tVar = this.f20344J;
            if (tVar != null) {
                tVar.e(f6);
            }
            setVisibility(0);
            this.f20355k = fVar;
            setAlpha(0.0f);
            this.f20336B.setVisibility(0);
            this.f20337C.setVisibility(0);
            this.f20361q.removeTextChangedListener(this.f20353S);
            this.f20361q.addTextChangedListener(this.f20353S);
            EditText editText = this.f20361q;
            if (editText != null) {
                editable = editText.getText();
            } else {
                editable = null;
            }
            if (!TextUtils.isEmpty(editable)) {
                String trim = editable.toString().trim();
                k kVar = this.f20345K;
                if (kVar != null) {
                    kVar.f2163u.filter(trim);
                }
                M3.h hVar = this.f20367w;
                if (hVar != null) {
                    hVar.f2153v.filter(trim);
                }
            } else {
                k kVar2 = this.f20345K;
                if (kVar2 != null) {
                    kVar2.f2163u.filter(null);
                }
            }
            this.f20361q.requestFocus();
            if (this.f20368x == null && getViewTreeObserver().isAlive()) {
                this.f20368x = new ViewTreeObserver.OnPreDrawListener() { // from class: L3.b
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        SearchBoxBackground searchBoxBackground;
                        SearchViewLayout searchViewLayout = SearchViewLayout.this;
                        f fVar3 = searchViewLayout.f20355k;
                        if (fVar3 == f.f2063k || fVar3 == f.f2065m) {
                            if (Launcher.isUseLiquidGlass && (searchBoxBackground = searchViewLayout.f20363s) != null) {
                                searchBoxBackground.b0();
                            }
                            searchViewLayout.M(true);
                        }
                        return true;
                    }
                };
                getViewTreeObserver().addOnPreDrawListener(this.f20368x);
            }
            e eVar = this.f20346L;
            if (eVar != null) {
                eVar.onSearchViewOpened();
            }
        }
    }

    public final void K() {
        this.f20354T = M.f24670x;
        RecyclerView recyclerView = this.f20337C;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.f20337C.getChildAt(i6);
                if (childAt instanceof BubbleTextView) {
                    ((BubbleTextView) childAt).q0();
                }
            }
            this.f20337C.getRecycledViewPool().a();
        }
    }

    public final Bitmap L() {
        Launcher launcher = this.f20358n;
        if (launcher == null) {
            return null;
        }
        Bitmap blurGlassWallpaper = launcher.getBlurGlassWallpaper();
        if (blurGlassWallpaper != null && !blurGlassWallpaper.isRecycled()) {
            return blurGlassWallpaper;
        }
        if (this.f20358n.getBlurWallpaperProvider() == null) {
            return null;
        }
        return this.f20358n.getBlurWallpaperProvider().g;
    }

    public final void M(boolean z5) {
        RecyclerView recyclerView;
        if (M.K() && (recyclerView = this.f20337C) != null) {
            int childCount = recyclerView.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.f20337C.getChildAt(i6);
                if (childAt instanceof BubbleTextView) {
                    BubbleTextView bubbleTextView = (BubbleTextView) childAt;
                    if (z5) {
                        bubbleTextView.u0();
                    } else {
                        bubbleTextView.v0();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(boolean z5) {
        boolean z6;
        float f6;
        NestedScrollView nestedScrollView;
        if (Launcher.isUseLiquidGlass && this.f20363s != null && this.f20340F != null) {
            if (!P.f()) {
                if (this.f20342H) {
                    D();
                    return;
                }
                return;
            }
            if (this.f20355k != f.f2066n && (nestedScrollView = this.f20341G) != null && this.f20340F != null) {
                if (this.f20340F.getScrollY() + nestedScrollView.getScrollY() > 0) {
                    z6 = true;
                    if (Build.VERSION.SDK_INT < 33) {
                        this.f20340F.setCaptureEnabled(z6);
                        if (z6 != this.f20342H) {
                            this.f20342H = z6;
                            this.f20363s.invalidate();
                            return;
                        } else {
                            if (z6) {
                                this.f20363s.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                    if (z6) {
                        if (this.f20344J == null) {
                            float f7 = getResources().getDisplayMetrics().density;
                            Launcher launcher = this.f20358n;
                            float f8 = 0.0f;
                            if (launcher != null && launcher.getBlurWallpaperProvider() != null) {
                                f6 = launcher.getBlurWallpaperProvider().j();
                            } else {
                                f6 = 0.0f;
                            }
                            SearchBoxBackground searchBoxBackground = this.f20363s;
                            OverScrollLayout overScrollLayout = this.f20340F;
                            if (f7 > 0.0f) {
                                f8 = f6 / f7;
                            }
                            t tVar = new t(searchBoxBackground, overScrollLayout, f8);
                            this.f20344J = tVar;
                            tVar.e(f6);
                        }
                        if (this.f20358n != null) {
                            t tVar2 = this.f20344J;
                            Bitmap L5 = L();
                            Launcher launcher2 = this.f20358n;
                            int i6 = launcher2.screenWidth;
                            int i7 = launcher2.screenHeight;
                            tVar2.f22951l = L5;
                            tVar2.f22952m = Math.max(0, i6);
                            tVar2.f22953n = Math.max(0, i7);
                        }
                        this.f20342H = true;
                        this.f20344J.d(z5);
                        return;
                    }
                    if (this.f20342H) {
                        D();
                        return;
                    }
                    return;
                }
            }
            z6 = false;
            if (Build.VERSION.SDK_INT < 33) {
            }
        }
    }

    @Override // l3.InterfaceC1892e
    public final void a() {
        float f6;
        Launcher launcher = this.f20358n;
        if (launcher != null && launcher.getBlurWallpaperProvider() != null) {
            f6 = launcher.getBlurWallpaperProvider().j();
        } else {
            f6 = 0.0f;
        }
        this.f20343I = f6;
        t tVar = this.f20344J;
        if (tVar != null) {
            tVar.e(f6);
        }
        post(new c(this, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getKeyCode() == 4) {
            y();
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f20355k == f.f2065m) {
            MotionEvent.actionToString(motionEvent.getActionMasked());
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public f getState() {
        return this.f20355k;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        EditText editText;
        if (view != null) {
            int id = view.getId();
            Context context = this.f20357m;
            if (id == R.id.search_web) {
                EditText editText2 = this.f20361q;
                if (editText2 != null) {
                    String valueOf = String.valueOf(editText2.getText());
                    if (!TextUtils.isEmpty(valueOf)) {
                        try {
                            Intent intent = new Intent("android.intent.action.WEB_SEARCH");
                            intent.putExtra("query", valueOf);
                            context.startActivity(intent);
                            return;
                        } catch (Throwable unused) {
                            Toast.makeText(context, R.string.application_not_found, 0).show();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (id == R.id.search_store) {
                EditText editText3 = this.f20361q;
                if (editText3 != null) {
                    String valueOf2 = String.valueOf(editText3.getText());
                    if (!TextUtils.isEmpty(valueOf2)) {
                        try {
                            try {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://search").buildUpon().appendQueryParameter("c", "apps").appendQueryParameter("q", valueOf2).build()));
                                return;
                            } catch (Throwable unused2) {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/search?q=".concat(valueOf2))));
                                Toast.makeText(context, R.string.application_not_found, 0).show();
                                return;
                            }
                        } catch (Throwable th) {
                            th.getMessage();
                            Toast.makeText(context, R.string.application_not_found, 0).show();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (id == R.id.search_maps) {
                EditText editText4 = this.f20361q;
                if (editText4 != null) {
                    String valueOf3 = String.valueOf(editText4.getText());
                    if (!TextUtils.isEmpty(valueOf3)) {
                        try {
                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=".concat(valueOf3)));
                            intent2.setPackage("com.google.android.apps.maps");
                            context.startActivity(intent2);
                            return;
                        } catch (Throwable unused3) {
                            Toast.makeText(context, R.string.application_not_found, 0).show();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (id == R.id.result_layout) {
                y();
                return;
            }
            if (id == R.id.action_voice) {
                Intent intent3 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
                intent3.putExtra("android.speech.extra.PROMPT", this.f20360p);
                intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
                intent3.putExtra("android.speech.extra.MAX_RESULTS", 1);
                if (context instanceof Activity) {
                    ((Activity) context).startActivityForResult(intent3, 42);
                    return;
                }
                return;
            }
            if (id == R.id.action_clear && (editText = this.f20361q) != null) {
                editText.setText("");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        A();
        D();
        OverScrollLayout overScrollLayout = this.f20340F;
        if (overScrollLayout != null) {
            overScrollLayout.setOnSourceInvalidatedListener(null);
            this.f20340F.setOnScrollChangedListener(null);
            this.f20340F.setOnOverScrollFinishListener(null);
        }
        SearchBoxBackground searchBoxBackground = this.f20363s;
        if (searchBoxBackground != null) {
            searchBoxBackground.setLiveBackdropSource(null);
        }
        t tVar = this.f20344J;
        if (tVar != null) {
            tVar.c();
            this.f20344J = null;
        }
        k0 k0Var = this.f20359o;
        if (k0Var != null) {
            k0Var.l(this);
        }
        Launcher launcher = this.f20358n;
        if (launcher != null && launcher.getBlurWallpaperProvider() != null) {
            launcher.getBlurWallpaperProvider().u(this);
        }
        this.f20347M.removeCallbacksAndMessages(null);
        ?? r02 = this.f20349O;
        if (r02 != 0) {
            r02.b();
        }
        M3.c cVar = this.f20366v;
        if (cVar != null) {
            if (!cVar.g) {
                cVar.g = true;
                cVar.f2128c.removeCallbacksAndMessages(null);
                if (cVar.f2130f) {
                    try {
                        cVar.f2126a.unregisterContentObserver(cVar.f2129d);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    cVar.f2130f = false;
                }
                cVar.f2127b.shutdownNow();
                cVar.e = null;
            }
            this.f20366v = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        SearchBoxBackground searchBoxBackground;
        int max;
        super.onLayout(z5, i6, i7, i8, i9);
        ConstraintLayout constraintLayout = this.f20362r;
        boolean z6 = false;
        if (constraintLayout != null && this.f20340F != null && this.f20341G != null && constraintLayout.getBottom() > 0 && this.f20341G.getPaddingTop() != (max = Math.max(0, (this.f20362r.getBottom() - this.f20340F.getTop()) + this.f20356l))) {
            NestedScrollView nestedScrollView = this.f20341G;
            nestedScrollView.setPadding(nestedScrollView.getPaddingLeft(), max, this.f20341G.getPaddingRight(), this.f20341G.getPaddingBottom());
        }
        if (Launcher.isUseLiquidGlass && (searchBoxBackground = this.f20363s) != null) {
            searchBoxBackground.b0();
            N(false);
        }
        if (z5 && this.f20355k != f.f2066n) {
            if (getTranslationY() != 0.0f) {
                z6 = true;
            }
            M(z6);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        k0 k0Var;
        if (str != null && str.equals("dark_mode") && (k0Var = this.f20359o) != null) {
            setDarkMode(k0Var.b("dark_mode"));
        }
    }

    @Override // l3.InterfaceC1892e
    public final void q() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i6, Rect rect) {
        if (isFocusable() && this.f20361q.requestFocus(i6, rect)) {
            return true;
        }
        return false;
    }

    public void setDarkMode(boolean z5) {
        int i6;
        this.f20363s.setDarkModeTransparentBackground(z5);
        RecyclerView recyclerView = this.f20337C;
        Context context = getContext();
        if (z5) {
            i6 = R.color.folder_color_dark;
        } else {
            i6 = R.color.white_30;
        }
        recyclerView.setBackgroundColor(i.l(context, i6));
        setDarkModeForOtherSearch(z5);
    }

    public void setEditText(String str) {
        EditText editText = this.f20361q;
        if (editText != null) {
            editText.setText(str);
        }
    }

    public void setSearchViewListener(e eVar) {
        this.f20346L = eVar;
    }

    public void setState(boolean z5) {
        f fVar;
        EditText editText;
        f fVar2 = f.f2066n;
        if (z5) {
            fVar = f.f2064l;
        } else {
            fVar = fVar2;
        }
        this.f20355k = fVar;
        if (z5) {
            A();
            EditText editText2 = this.f20361q;
            if (editText2 != null) {
                editText2.requestFocus();
            }
            boolean z6 = true;
            if (this.f20355k != fVar2 && (editText = this.f20361q) != null) {
                editText.requestFocus();
                InputMethodManager inputMethodManager = this.f20348N;
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(editText, 1);
                }
            }
            N(true);
            if (getTranslationY() == 0.0f) {
                z6 = false;
            }
            M(z6);
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f6) {
        SearchBoxBackground searchBoxBackground;
        float translationY = getTranslationY();
        super.setTranslationY(f6);
        e eVar = this.f20346L;
        if (eVar != null) {
            eVar.onSearchViewTranslationYChanged(f6);
        }
        if (this.f20355k != f.f2066n && translationY != f6) {
            if (Launcher.isUseLiquidGlass && (searchBoxBackground = this.f20363s) != null) {
                searchBoxBackground.b0();
            }
            M(true);
        }
    }

    public void setUseTransparency(boolean z5) {
    }

    public void setVoiceHintPrompt(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f20360p = str;
        } else {
            this.f20360p = this.f20357m.getString(R.string.hint_prompt);
        }
    }

    public final void y() {
        f fVar;
        f fVar2 = this.f20355k;
        if (fVar2 != f.f2066n && fVar2 != (fVar = f.f2065m)) {
            this.f20355k = fVar;
            Handler handler = this.f20347M;
            if (handler != null) {
                handler.removeCallbacks(this.f20351Q);
                handler.removeCallbacks(this.f20352R);
            }
            A();
            D();
            this.f20361q.removeTextChangedListener(this.f20353S);
            this.f20361q.setText("");
            F(false);
            G(true);
            if (this.f20361q.length() == 0) {
                LinearLayout linearLayout = this.f20339E;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                this.f20364t.setVisibility(8);
                this.f20365u.setVisibility(8);
            }
            animate().alpha(0.0f).setDuration(368L).setInterpolator(new DecelerateInterpolator()).setListener(new B0.l(4, this)).setUpdateListener(new D3.k(1, this)).start();
            e eVar = this.f20346L;
            if (eVar != null) {
                eVar.onSearchViewClosed(368);
            }
        }
    }

    @Override // l3.InterfaceC1892e
    public final void j() {
    }
}
