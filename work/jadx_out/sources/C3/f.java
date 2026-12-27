package C3;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.renderscript.R;
import r0.e0;

/* loaded from: classes.dex */
public final class f extends e0 {

    /* renamed from: E, reason: collision with root package name */
    public final ImageView f755E;

    /* renamed from: F, reason: collision with root package name */
    public final TextView f756F;

    /* renamed from: G, reason: collision with root package name */
    public final /* synthetic */ d f757G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(d dVar, View view) {
        super(view);
        this.f757G = dVar;
        this.f755E = (ImageView) view.findViewById(R.id.contact_avatar);
        this.f756F = (TextView) view.findViewById(R.id.contact_name);
        view.setOnClickListener(new e(this));
    }
}
