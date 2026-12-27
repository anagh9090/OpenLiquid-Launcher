package K3;

import com.luutinhit.launcher6.Launcher;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public Launcher f2008a;

    /* renamed from: b, reason: collision with root package name */
    public List f2009b;

    public final void a(List list) {
        if (this.f2009b == null) {
            this.f2009b = new ArrayList();
        }
        if (list != null && this.f2009b.equals(list)) {
            return;
        }
        this.f2009b = list;
        this.f2008a.updateIconBadges(list);
    }
}
