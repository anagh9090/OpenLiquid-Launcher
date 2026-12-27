package I3;

import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.luutinhit.launcher6.appslibrary.y;
import com.luutinhit.launcherios.searchview.SearchViewLayout;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements TextView.OnEditorActionListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1694k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f1695l;

    public /* synthetic */ h(KeyEvent.Callback callback, int i6) {
        this.f1694k = i6;
        this.f1695l = callback;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
        KeyEvent.Callback callback = this.f1695l;
        switch (this.f1694k) {
            case 0:
                j jVar = (j) callback;
                if (i6 != 6) {
                    jVar.getClass();
                    if (keyEvent == null || keyEvent.getKeyCode() != 66 || keyEvent.getAction() != 1) {
                        return false;
                    }
                }
                jVar.f();
                return true;
            case 1:
                int i7 = SearchViewLayout.f20334U;
                SearchViewLayout searchViewLayout = (SearchViewLayout) callback;
                InputMethodManager inputMethodManager = searchViewLayout.f20348N;
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(searchViewLayout.getWindowToken(), 0);
                }
                return true;
            default:
                y yVar = (y) callback;
                if (i6 != 6) {
                    yVar.getClass();
                    if (keyEvent == null || keyEvent.getKeyCode() != 66 || keyEvent.getAction() != 1) {
                        return false;
                    }
                }
                yVar.g();
                return true;
        }
    }
}
