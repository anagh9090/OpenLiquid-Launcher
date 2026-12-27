package T3;

import android.text.Html;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.o;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public class d extends o {
    @Override // androidx.fragment.app.o
    public final View x(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.fragment_about, viewGroup, false);
        Toolbar toolbar = (Toolbar) inflate.findViewById(R.id.toolbar);
        toolbar.setNavigationIcon(N().getDrawable(R.drawable.ic_back));
        toolbar.setNavigationOnClickListener(new c(this));
        TextView textView = (TextView) inflate.findViewById(R.id.textView);
        textView.setText(new SpannableString(Html.fromHtml(p().getString(R.string.about))));
        textView.setMovementMethod(new LinkMovementMethod());
        return inflate;
    }

    @Override // androidx.fragment.app.o
    public final void z() {
        this.f6183N = true;
    }
}
