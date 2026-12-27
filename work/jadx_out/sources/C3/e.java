package C3;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.luutinhit.launcher6.leftpage.widgets.F;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class e implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f f754k;

    public e(f fVar) {
        this.f754k = fVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        f fVar = this.f754k;
        d dVar = fVar.f757G;
        d dVar2 = fVar.f757G;
        Objects.toString(dVar.f750q);
        try {
            List list = dVar2.f750q;
            if (list != null && list.size() > 0 && ((F) dVar2.f750q.get(fVar.h())).f18628c != null && ((F) dVar2.f750q.get(fVar.h())).f18628c.size() > 0) {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + ((String) ((F) dVar2.f750q.get(fVar.h())).f18628c.get(0))));
                intent.setFlags(268435456);
                dVar2.f748o.startActivity(intent);
                return;
            }
            Intent intent2 = new Intent("android.intent.action.DIAL");
            intent2.setFlags(268435456);
            dVar2.f748o.startActivity(intent2);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
