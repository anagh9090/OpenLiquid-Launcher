package B3;

import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.material.textfield.TextInputLayout;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import com.luutinhit.launcherios.themestudio.PopularThemesActivity;
import o4.CallableC1990a;
import o4.RunnableC1991b;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public final class s implements TextWatcher {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f589k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f590l;

    public /* synthetic */ s(int i6, Object obj) {
        this.f589k = i6;
        this.f590l = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.f589k) {
            case 0:
            case 1:
                return;
            case 2:
                T2.g gVar = (T2.g) this.f590l;
                if (gVar.f3255a.getSuffixText() == null) {
                    gVar.e(T2.g.d(gVar));
                    return;
                }
                return;
            case 3:
                TextInputLayout textInputLayout = (TextInputLayout) this.f590l;
                textInputLayout.t(!textInputLayout.f16380R0, false);
                if (textInputLayout.f16417v) {
                    textInputLayout.m(editable.length());
                }
                if (textInputLayout.f16349C) {
                    textInputLayout.u(editable.length());
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                WallpaperActivity wallpaperActivity = (WallpaperActivity) this.f590l;
                if (wallpaperActivity.f0 && !wallpaperActivity.f20014x0) {
                    WallpaperActivity wallpaperActivity2 = (WallpaperActivity) this.f590l;
                    wallpaperActivity2.f20004n0.removeCallbacks(wallpaperActivity2.f20015y0);
                    WallpaperActivity wallpaperActivity3 = (WallpaperActivity) this.f590l;
                    wallpaperActivity3.f20004n0.postDelayed(wallpaperActivity3.f20015y0, 420L);
                    return;
                }
                return;
            case 6:
            default:
                return;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        int i9 = this.f589k;
    }

    /* JADX WARN: Type inference failed for: r5v10, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r5v4, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        Handler handler;
        String str;
        int i9 = 8;
        int i10 = 0;
        Object obj = this.f590l;
        switch (this.f589k) {
            case 0:
                WidgetsContainerView widgetsContainerView = (WidgetsContainerView) obj;
                if (!widgetsContainerView.f19421p0) {
                    AppCompatImageView appCompatImageView = widgetsContainerView.f0;
                    if (!TextUtils.isEmpty(charSequence)) {
                        i9 = 0;
                    }
                    appCompatImageView.setVisibility(i9);
                    ?? r5 = widgetsContainerView.f19422q0;
                    if (r5 != 0 && !r5.e()) {
                        widgetsContainerView.f19422q0.b();
                    }
                    try {
                        new CallableC1990a(new m(i10, widgetsContainerView, charSequence)).T(AbstractC2142f.f24195b).R(new RunnableC1991b(new R0.f(2, widgetsContainerView), g4.b.a(), 0));
                        return;
                    } catch (NullPointerException e) {
                        throw e;
                    } catch (Throwable th) {
                        throw Up.h(th, "subscribeActual failed", th);
                    }
                }
                return;
            case 1:
                int i11 = SearchViewLayout.f20334U;
                SearchViewLayout searchViewLayout = (SearchViewLayout) obj;
                if (searchViewLayout.f20355k != L3.f.f2066n && (handler = searchViewLayout.f20347M) != null && charSequence != null) {
                    if (charSequence.length() > 0) {
                        SearchViewLayout.w(searchViewLayout);
                        LinearLayout linearLayout = searchViewLayout.f20339E;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(0);
                        }
                    } else {
                        LinearLayout linearLayout2 = searchViewLayout.f20339E;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                    }
                    A3.h hVar = searchViewLayout.f20350P;
                    handler.removeCallbacks(hVar);
                    handler.post(hVar);
                }
                if (!TextUtils.isEmpty(searchViewLayout.f20361q.getText())) {
                    searchViewLayout.G(false);
                    searchViewLayout.F(true);
                    return;
                } else {
                    searchViewLayout.F(false);
                    searchViewLayout.G(true);
                    return;
                }
            case 2:
            case 3:
                return;
            case 4:
                com.luutinhit.launcher6.appslibrary.n nVar = (com.luutinhit.launcher6.appslibrary.n) obj;
                if (nVar.f17748y != null) {
                    nVar.f17721D.removeCallbacksAndMessages(null);
                    Message obtain = Message.obtain();
                    obtain.obj = charSequence.toString();
                    nVar.f17721D.sendMessage(obtain);
                    return;
                }
                return;
            case 5:
                return;
            case 6:
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = "";
                }
                PopularThemesActivity popularThemesActivity = (PopularThemesActivity) obj;
                popularThemesActivity.f20397g0 = str;
                popularThemesActivity.F();
                return;
            default:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.f5198z.getText();
                searchView.f5190i0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.x(true ^ isEmpty);
                if (searchView.f5189h0 && !searchView.f5183a0 && isEmpty) {
                    searchView.f5164E.setVisibility(8);
                    i9 = 0;
                }
                searchView.f5166G.setVisibility(i9);
                searchView.t();
                searchView.w();
                charSequence.toString();
                return;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(Editable editable) {
    }

    private final void d(Editable editable) {
    }

    private final void e(Editable editable) {
    }

    private final void f(int i6, int i7, int i8, CharSequence charSequence) {
    }

    private final void g(int i6, int i7, int i8, CharSequence charSequence) {
    }

    private final void h(int i6, int i7, int i8, CharSequence charSequence) {
    }

    private final void i(int i6, int i7, int i8, CharSequence charSequence) {
    }

    private final void j(int i6, int i7, int i8, CharSequence charSequence) {
    }

    private final void k(int i6, int i7, int i8, CharSequence charSequence) {
    }

    private final void l(int i6, int i7, int i8, CharSequence charSequence) {
    }

    private final void m(int i6, int i7, int i8, CharSequence charSequence) {
    }

    private final void n(int i6, int i7, int i8, CharSequence charSequence) {
    }

    private final void o(int i6, int i7, int i8, CharSequence charSequence) {
    }

    private final void p(int i6, int i7, int i8, CharSequence charSequence) {
    }
}
