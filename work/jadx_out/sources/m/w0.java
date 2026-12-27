package m;

import android.view.KeyEvent;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;

/* loaded from: classes.dex */
public final class w0 implements TextView.OnEditorActionListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ SearchView f22655k;

    public w0(SearchView searchView) {
        this.f22655k = searchView;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
        this.f22655k.s();
        return true;
    }
}
