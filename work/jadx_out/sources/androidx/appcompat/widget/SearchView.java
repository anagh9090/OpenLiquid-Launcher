package androidx.appcompat.widget;

import A4.f;
import B3.s;
import D3.m;
import O.S;
import T2.ViewOnFocusChangeListenerC0118a;
import T2.u;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import com.google.android.renderscript.R;
import f.AbstractC1735a;
import g2.e;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import k.InterfaceC1846b;
import m.A0;
import m.B0;
import m.C1942v;
import m.D0;
import m.u0;
import m.v0;
import m.w0;
import m.x0;
import m.y0;
import m.z0;

/* loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements InterfaceC1846b {

    /* renamed from: q0, reason: collision with root package name */
    public static final f f5159q0;

    /* renamed from: A, reason: collision with root package name */
    public final View f5160A;

    /* renamed from: B, reason: collision with root package name */
    public final View f5161B;

    /* renamed from: C, reason: collision with root package name */
    public final View f5162C;

    /* renamed from: D, reason: collision with root package name */
    public final ImageView f5163D;

    /* renamed from: E, reason: collision with root package name */
    public final ImageView f5164E;

    /* renamed from: F, reason: collision with root package name */
    public final ImageView f5165F;

    /* renamed from: G, reason: collision with root package name */
    public final ImageView f5166G;

    /* renamed from: H, reason: collision with root package name */
    public final View f5167H;

    /* renamed from: I, reason: collision with root package name */
    public B0 f5168I;

    /* renamed from: J, reason: collision with root package name */
    public final Rect f5169J;

    /* renamed from: K, reason: collision with root package name */
    public final Rect f5170K;

    /* renamed from: L, reason: collision with root package name */
    public final int[] f5171L;

    /* renamed from: M, reason: collision with root package name */
    public final int[] f5172M;

    /* renamed from: N, reason: collision with root package name */
    public final ImageView f5173N;

    /* renamed from: O, reason: collision with root package name */
    public final Drawable f5174O;

    /* renamed from: P, reason: collision with root package name */
    public final int f5175P;

    /* renamed from: Q, reason: collision with root package name */
    public final int f5176Q;

    /* renamed from: R, reason: collision with root package name */
    public final Intent f5177R;

    /* renamed from: S, reason: collision with root package name */
    public final Intent f5178S;

    /* renamed from: T, reason: collision with root package name */
    public final CharSequence f5179T;

    /* renamed from: U, reason: collision with root package name */
    public View.OnFocusChangeListener f5180U;

    /* renamed from: V, reason: collision with root package name */
    public View.OnClickListener f5181V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f5182W;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f5183a0;

    /* renamed from: b0, reason: collision with root package name */
    public S.a f5184b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f5185c0;

    /* renamed from: d0, reason: collision with root package name */
    public CharSequence f5186d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f5187e0;
    public boolean f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f5188g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f5189h0;

    /* renamed from: i0, reason: collision with root package name */
    public CharSequence f5190i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f5191j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f5192k0;

    /* renamed from: l0, reason: collision with root package name */
    public SearchableInfo f5193l0;

    /* renamed from: m0, reason: collision with root package name */
    public Bundle f5194m0;

    /* renamed from: n0, reason: collision with root package name */
    public final u0 f5195n0;

    /* renamed from: o0, reason: collision with root package name */
    public final u0 f5196o0;

    /* renamed from: p0, reason: collision with root package name */
    public final WeakHashMap f5197p0;

    /* renamed from: z, reason: collision with root package name */
    public final SearchAutoComplete f5198z;

    /* loaded from: classes.dex */
    public static class SearchAutoComplete extends C1942v {

        /* renamed from: o, reason: collision with root package name */
        public int f5199o;

        /* renamed from: p, reason: collision with root package name */
        public SearchView f5200p;

        /* renamed from: q, reason: collision with root package name */
        public boolean f5201q;

        /* renamed from: r, reason: collision with root package name */
        public final c f5202r;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5202r = new c(this);
            this.f5199o = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i6 = configuration.screenWidthDp;
            int i7 = configuration.screenHeightDp;
            if (i6 >= 960 && i7 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i6 < 600) {
                if (i6 < 640 || i7 < 480) {
                    return 160;
                }
                return 192;
            }
            return 192;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                setInputMethodMode(1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            f fVar = SearchView.f5159q0;
            fVar.getClass();
            f.a();
            Method method = fVar.f170c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            if (this.f5199o > 0 && !super.enoughToFilter()) {
                return false;
            }
            return true;
        }

        @Override // m.C1942v, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f5201q) {
                c cVar = this.f5202r;
                removeCallbacks(cVar);
                post(cVar);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z5, int i6, Rect rect) {
            super.onFocusChanged(z5, i6, rect);
            SearchView searchView = this.f5200p;
            searchView.y(searchView.f5183a0);
            searchView.post(searchView.f5195n0);
            if (searchView.f5198z.hasFocus()) {
                searchView.n();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i6, KeyEvent keyEvent) {
            if (i6 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f5200p.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i6, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z5) {
            super.onWindowFocusChanged(z5);
            if (z5 && this.f5200p.hasFocus() && getVisibility() == 0) {
                this.f5201q = true;
                Context context = getContext();
                f fVar = SearchView.f5159q0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z5) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            c cVar = this.f5202r;
            if (!z5) {
                this.f5201q = false;
                removeCallbacks(cVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (inputMethodManager.isActive(this)) {
                    this.f5201q = false;
                    removeCallbacks(cVar);
                    inputMethodManager.showSoftInput(this, 0);
                    return;
                }
                this.f5201q = true;
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f5200p = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i6) {
            super.setThreshold(i6);
            this.f5199o = i6;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [A4.f, java.lang.Object] */
    static {
        f fVar = null;
        if (Build.VERSION.SDK_INT < 29) {
            ?? obj = new Object();
            obj.f168a = null;
            obj.f169b = null;
            obj.f170c = null;
            f.a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                obj.f168a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                obj.f169b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                obj.f170c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            fVar = obj;
        }
        f5159q0 = fVar;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        int length;
        SearchAutoComplete searchAutoComplete = this.f5198z;
        searchAutoComplete.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        searchAutoComplete.setSelection(length);
    }

    @Override // k.InterfaceC1846b
    public final void a() {
        if (this.f5191j0) {
            return;
        }
        this.f5191j0 = true;
        SearchAutoComplete searchAutoComplete = this.f5198z;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.f5192k0 = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f5198z;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f0 = false;
    }

    @Override // k.InterfaceC1846b
    public final void d() {
        SearchAutoComplete searchAutoComplete = this.f5198z;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.f5190i0 = "";
        clearFocus();
        y(true);
        searchAutoComplete.setImeOptions(this.f5192k0);
        this.f5191j0 = false;
    }

    public int getImeOptions() {
        return this.f5198z.getImeOptions();
    }

    public int getInputType() {
        return this.f5198z.getInputType();
    }

    public int getMaxWidth() {
        return this.f5188g0;
    }

    public CharSequence getQuery() {
        return this.f5198z.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f5186d0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f5193l0;
        if (searchableInfo != null && searchableInfo.getHintId() != 0) {
            return getContext().getText(this.f5193l0.getHintId());
        }
        return this.f5179T;
    }

    public int getSuggestionCommitIconResId() {
        return this.f5176Q;
    }

    public int getSuggestionRowLayout() {
        return this.f5175P;
    }

    public S.a getSuggestionsAdapter() {
        return this.f5184b0;
    }

    public final Intent l(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f5190i0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f5194m0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f5193l0.getSearchActivity());
        return intent;
    }

    public final Intent m(Intent intent, SearchableInfo searchableInfo) {
        String str;
        String str2;
        String str3;
        int i6;
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f5194m0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        if (searchableInfo.getVoiceLanguageModeId() != 0) {
            str = resources.getString(searchableInfo.getVoiceLanguageModeId());
        } else {
            str = "free_form";
        }
        String str4 = null;
        if (searchableInfo.getVoicePromptTextId() != 0) {
            str2 = resources.getString(searchableInfo.getVoicePromptTextId());
        } else {
            str2 = null;
        }
        if (searchableInfo.getVoiceLanguageId() != 0) {
            str3 = resources.getString(searchableInfo.getVoiceLanguageId());
        } else {
            str3 = null;
        }
        if (searchableInfo.getVoiceMaxResults() != 0) {
            i6 = searchableInfo.getVoiceMaxResults();
        } else {
            i6 = 1;
        }
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", str);
        intent3.putExtra("android.speech.extra.PROMPT", str2);
        intent3.putExtra("android.speech.extra.LANGUAGE", str3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", i6);
        if (searchActivity != null) {
            str4 = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", str4);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void n() {
        int i6 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f5198z;
        if (i6 >= 29) {
            searchAutoComplete.refreshAutoCompleteResults();
            return;
        }
        f fVar = f5159q0;
        fVar.getClass();
        f.a();
        Method method = fVar.f168a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        f.a();
        Method method2 = fVar.f169b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    public final void o() {
        SearchAutoComplete searchAutoComplete = this.f5198z;
        if (TextUtils.isEmpty(searchAutoComplete.getText())) {
            if (this.f5182W) {
                clearFocus();
                y(true);
                return;
            }
            return;
        }
        searchAutoComplete.setText("");
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f5195n0);
        post(this.f5196o0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (z5) {
            int[] iArr = this.f5171L;
            SearchAutoComplete searchAutoComplete = this.f5198z;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f5172M;
            getLocationInWindow(iArr2);
            int i10 = iArr[1] - iArr2[1];
            int i11 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i11;
            int height = searchAutoComplete.getHeight() + i10;
            Rect rect = this.f5169J;
            rect.set(i11, i10, width, height);
            int i12 = rect.left;
            int i13 = rect.right;
            int i14 = i9 - i7;
            Rect rect2 = this.f5170K;
            rect2.set(i12, 0, i13, i14);
            B0 b02 = this.f5168I;
            if (b02 == null) {
                B0 b03 = new B0(searchAutoComplete, rect2, rect);
                this.f5168I = b03;
                setTouchDelegate(b03);
            } else {
                b02.f22341b.set(rect2);
                Rect rect3 = b02.f22343d;
                rect3.set(rect2);
                int i15 = -b02.e;
                rect3.inset(i15, i15);
                b02.f22342c.set(rect);
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        if (this.f5183a0) {
            super.onMeasure(i6, i7);
            return;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode == 1073741824 && (i8 = this.f5188g0) > 0) {
                    size = Math.min(i8, size);
                }
            } else {
                size = this.f5188g0;
                if (size <= 0) {
                    size = getPreferredWidth();
                }
            }
        } else {
            int i9 = this.f5188g0;
            size = i9 > 0 ? Math.min(i9, size) : Math.min(getPreferredWidth(), size);
        }
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                size2 = getPreferredHeight();
            }
        } else {
            size2 = Math.min(getPreferredHeight(), size2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof A0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        A0 a02 = (A0) parcelable;
        super.onRestoreInstanceState(a02.f3533k);
        y(a02.f22335m);
        requestLayout();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [m.A0, android.os.Parcelable, U.b] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? bVar = new U.b(super.onSaveInstanceState());
        bVar.f22335m = this.f5183a0;
        return bVar;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z5) {
        super.onWindowFocusChanged(z5);
        post(this.f5195n0);
    }

    public final void p(int i6) {
        Uri parse;
        String r5;
        Cursor cursor = this.f5184b0.f3012m;
        if (cursor != null && cursor.moveToPosition(i6)) {
            Intent intent = null;
            try {
                try {
                    int i7 = D0.f22354H;
                    String r6 = D0.r(cursor, cursor.getColumnIndex("suggest_intent_action"));
                    if (r6 == null) {
                        r6 = this.f5193l0.getSuggestIntentAction();
                    }
                    if (r6 == null) {
                        r6 = "android.intent.action.SEARCH";
                    }
                    String r7 = D0.r(cursor, cursor.getColumnIndex("suggest_intent_data"));
                    if (r7 == null) {
                        r7 = this.f5193l0.getSuggestIntentData();
                    }
                    if (r7 != null && (r5 = D0.r(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                        r7 = r7 + "/" + Uri.encode(r5);
                    }
                    if (r7 == null) {
                        parse = null;
                    } else {
                        parse = Uri.parse(r7);
                    }
                    intent = l(r6, parse, D0.r(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), D0.r(cursor, cursor.getColumnIndex("suggest_intent_query")));
                } catch (RuntimeException unused) {
                }
            } catch (RuntimeException unused2) {
                cursor.getPosition();
            }
            if (intent != null) {
                try {
                    getContext().startActivity(intent);
                } catch (RuntimeException unused3) {
                    intent.toString();
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f5198z;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void q(int i6) {
        Editable text = this.f5198z.getText();
        Cursor cursor = this.f5184b0.f3012m;
        if (cursor != null) {
            if (cursor.moveToPosition(i6)) {
                String e = this.f5184b0.e(cursor);
                if (e != null) {
                    setQuery(e);
                    return;
                } else {
                    setQuery(text);
                    return;
                }
            }
            setQuery(text);
        }
    }

    public final void r(CharSequence charSequence) {
        setQuery(charSequence);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i6, Rect rect) {
        if (this.f0 || !isFocusable()) {
            return false;
        }
        if (!this.f5183a0) {
            boolean requestFocus = this.f5198z.requestFocus(i6, rect);
            if (requestFocus) {
                y(false);
            }
            return requestFocus;
        }
        return super.requestFocus(i6, rect);
    }

    public final void s() {
        SearchAutoComplete searchAutoComplete = this.f5198z;
        Editable text = searchAutoComplete.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            if (this.f5193l0 != null) {
                getContext().startActivity(l("android.intent.action.SEARCH", null, null, text.toString()));
            }
            searchAutoComplete.setImeVisibility(false);
            searchAutoComplete.dismissDropDown();
        }
    }

    public void setAppSearchData(Bundle bundle) {
        this.f5194m0 = bundle;
    }

    public void setIconified(boolean z5) {
        if (z5) {
            o();
            return;
        }
        y(false);
        SearchAutoComplete searchAutoComplete = this.f5198z;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f5181V;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z5) {
        if (this.f5182W == z5) {
            return;
        }
        this.f5182W = z5;
        y(z5);
        v();
    }

    public void setImeOptions(int i6) {
        this.f5198z.setImeOptions(i6);
    }

    public void setInputType(int i6) {
        this.f5198z.setInputType(i6);
    }

    public void setMaxWidth(int i6) {
        this.f5188g0 = i6;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f5180U = onFocusChangeListener;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f5181V = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f5186d0 = charSequence;
        v();
    }

    public void setQueryRefinementEnabled(boolean z5) {
        int i6;
        this.f5187e0 = z5;
        S.a aVar = this.f5184b0;
        if (aVar instanceof D0) {
            D0 d02 = (D0) aVar;
            if (z5) {
                i6 = 2;
            } else {
                i6 = 1;
            }
            d02.f22370z = i6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
    
        if (getContext().getPackageManager().resolveActivity(r0, 65536) != null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        int i6;
        this.f5193l0 = searchableInfo;
        Intent intent = null;
        boolean z5 = true;
        SearchAutoComplete searchAutoComplete = this.f5198z;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f5193l0.getImeOptions());
            int inputType = this.f5193l0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f5193l0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            S.a aVar = this.f5184b0;
            if (aVar != null) {
                aVar.b(null);
            }
            if (this.f5193l0.getSuggestAuthority() != null) {
                D0 d02 = new D0(getContext(), this, this.f5193l0, this.f5197p0);
                this.f5184b0 = d02;
                searchAutoComplete.setAdapter(d02);
                D0 d03 = (D0) this.f5184b0;
                if (this.f5187e0) {
                    i6 = 2;
                } else {
                    i6 = 1;
                }
                d03.f22370z = i6;
            }
            v();
        }
        SearchableInfo searchableInfo2 = this.f5193l0;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f5193l0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f5177R;
            } else if (this.f5193l0.getVoiceSearchLaunchRecognizer()) {
                intent = this.f5178S;
            }
            if (intent != null) {
            }
        }
        z5 = false;
        this.f5189h0 = z5;
        if (z5) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        y(this.f5183a0);
    }

    public void setSubmitButtonEnabled(boolean z5) {
        this.f5185c0 = z5;
        y(this.f5183a0);
    }

    public void setSuggestionsAdapter(S.a aVar) {
        this.f5184b0 = aVar;
        this.f5198z.setAdapter(aVar);
    }

    public final void t() {
        int i6;
        int[] iArr;
        boolean isEmpty = TextUtils.isEmpty(this.f5198z.getText());
        if (isEmpty && (!this.f5182W || this.f5191j0)) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        ImageView imageView = this.f5165F;
        imageView.setVisibility(i6);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            if (!isEmpty) {
                iArr = ViewGroup.ENABLED_STATE_SET;
            } else {
                iArr = ViewGroup.EMPTY_STATE_SET;
            }
            drawable.setState(iArr);
        }
    }

    public final void u() {
        int[] iArr;
        if (this.f5198z.hasFocus()) {
            iArr = ViewGroup.FOCUSED_STATE_SET;
        } else {
            iArr = ViewGroup.EMPTY_STATE_SET;
        }
        Drawable background = this.f5161B.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f5162C.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void v() {
        Drawable drawable;
        CharSequence queryHint = getQueryHint();
        if (queryHint == null) {
            queryHint = "";
        }
        boolean z5 = this.f5182W;
        SearchAutoComplete searchAutoComplete = this.f5198z;
        if (z5 && (drawable = this.f5174O) != null) {
            int textSize = (int) (searchAutoComplete.getTextSize() * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        searchAutoComplete.setHint(queryHint);
    }

    public final void w() {
        int i6;
        if ((this.f5185c0 || this.f5189h0) && !this.f5183a0 && (this.f5164E.getVisibility() == 0 || this.f5166G.getVisibility() == 0)) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        this.f5162C.setVisibility(i6);
    }

    public final void x(boolean z5) {
        int i6;
        boolean z6 = this.f5185c0;
        if (z6 && ((z6 || this.f5189h0) && !this.f5183a0 && hasFocus() && (z5 || !this.f5189h0))) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        this.f5164E.setVisibility(i6);
    }

    public final void y(boolean z5) {
        int i6;
        int i7;
        int i8;
        this.f5183a0 = z5;
        int i9 = 8;
        if (z5) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        boolean isEmpty = TextUtils.isEmpty(this.f5198z.getText());
        this.f5163D.setVisibility(i6);
        x(!isEmpty);
        if (z5) {
            i7 = 8;
        } else {
            i7 = 0;
        }
        this.f5160A.setVisibility(i7);
        ImageView imageView = this.f5173N;
        if (imageView.getDrawable() != null && !this.f5182W) {
            i8 = 0;
        } else {
            i8 = 8;
        }
        imageView.setVisibility(i8);
        t();
        if (this.f5189h0 && !this.f5183a0 && isEmpty) {
            this.f5164E.setVisibility(8);
            i9 = 0;
        }
        this.f5166G.setVisibility(i9);
        w();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f5169J = new Rect();
        this.f5170K = new Rect();
        this.f5171L = new int[2];
        this.f5172M = new int[2];
        this.f5195n0 = new u0(this, 0);
        this.f5196o0 = new u0(this, 1);
        this.f5197p0 = new WeakHashMap();
        a aVar = new a(this);
        b bVar = new b(this);
        w0 w0Var = new w0(this);
        int i7 = 2;
        u uVar = new u(i7, this);
        m mVar = new m(i7, this);
        s sVar = new s(7, this);
        int[] iArr = AbstractC1735a.f21347v;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i6, 0);
        e eVar = new e(context, obtainStyledAttributes);
        S.o(this, context, iArr, attributeSet, obtainStyledAttributes, i6);
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(9, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f5198z = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f5160A = findViewById(R.id.search_edit_frame);
        View findViewById = findViewById(R.id.search_plate);
        this.f5161B = findViewById;
        View findViewById2 = findViewById(R.id.submit_area);
        this.f5162C = findViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f5163D = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f5164E = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f5165F = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f5166G = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.f5173N = imageView5;
        findViewById.setBackground(eVar.t(10));
        findViewById2.setBackground(eVar.t(14));
        imageView.setImageDrawable(eVar.t(13));
        imageView2.setImageDrawable(eVar.t(7));
        imageView3.setImageDrawable(eVar.t(4));
        imageView4.setImageDrawable(eVar.t(16));
        imageView5.setImageDrawable(eVar.t(13));
        this.f5174O = eVar.t(12);
        e5.b.P(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.f5175P = obtainStyledAttributes.getResourceId(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.f5176Q = obtainStyledAttributes.getResourceId(5, 0);
        imageView.setOnClickListener(aVar);
        imageView3.setOnClickListener(aVar);
        imageView2.setOnClickListener(aVar);
        imageView4.setOnClickListener(aVar);
        searchAutoComplete.setOnClickListener(aVar);
        searchAutoComplete.addTextChangedListener(sVar);
        searchAutoComplete.setOnEditorActionListener(w0Var);
        searchAutoComplete.setOnItemClickListener(uVar);
        searchAutoComplete.setOnItemSelectedListener(mVar);
        searchAutoComplete.setOnKeyListener(bVar);
        searchAutoComplete.setOnFocusChangeListener(new ViewOnFocusChangeListenerC0118a(3, this));
        setIconifiedByDefault(obtainStyledAttributes.getBoolean(8, true));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f5179T = obtainStyledAttributes.getText(6);
        this.f5186d0 = obtainStyledAttributes.getText(11);
        int i8 = obtainStyledAttributes.getInt(3, -1);
        if (i8 != -1) {
            setImeOptions(i8);
        }
        int i9 = obtainStyledAttributes.getInt(2, -1);
        if (i9 != -1) {
            setInputType(i9);
        }
        setFocusable(obtainStyledAttributes.getBoolean(0, true));
        eVar.G();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f5177R = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f5178S = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f5167H = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new v0(0, this));
        }
        y(this.f5182W);
        v();
    }

    public void setOnCloseListener(x0 x0Var) {
    }

    public void setOnQueryTextListener(y0 y0Var) {
    }

    public void setOnSuggestionListener(z0 z0Var) {
    }
}
