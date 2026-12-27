package r0;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class e0 {

    /* renamed from: D, reason: collision with root package name */
    public static final List f23677D = Collections.EMPTY_LIST;

    /* renamed from: B, reason: collision with root package name */
    public RecyclerView f23679B;

    /* renamed from: C, reason: collision with root package name */
    public AbstractC2049D f23680C;

    /* renamed from: k, reason: collision with root package name */
    public final View f23681k;

    /* renamed from: l, reason: collision with root package name */
    public WeakReference f23682l;

    /* renamed from: t, reason: collision with root package name */
    public int f23690t;

    /* renamed from: m, reason: collision with root package name */
    public int f23683m = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f23684n = -1;

    /* renamed from: o, reason: collision with root package name */
    public long f23685o = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f23686p = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f23687q = -1;

    /* renamed from: r, reason: collision with root package name */
    public e0 f23688r = null;

    /* renamed from: s, reason: collision with root package name */
    public e0 f23689s = null;

    /* renamed from: u, reason: collision with root package name */
    public ArrayList f23691u = null;

    /* renamed from: v, reason: collision with root package name */
    public List f23692v = null;

    /* renamed from: w, reason: collision with root package name */
    public int f23693w = 0;

    /* renamed from: x, reason: collision with root package name */
    public C2065U f23694x = null;

    /* renamed from: y, reason: collision with root package name */
    public boolean f23695y = false;

    /* renamed from: z, reason: collision with root package name */
    public int f23696z = 0;

    /* renamed from: A, reason: collision with root package name */
    public int f23678A = -1;

    public e0(View view) {
        if (view != null) {
            this.f23681k = view;
            return;
        }
        throw new IllegalArgumentException("itemView may not be null");
    }

    public final void A(int i6, boolean z5) {
        if (this.f23684n == -1) {
            this.f23684n = this.f23683m;
        }
        if (this.f23687q == -1) {
            this.f23687q = this.f23683m;
        }
        if (z5) {
            this.f23687q += i6;
        }
        this.f23683m += i6;
        View view = this.f23681k;
        if (view.getLayoutParams() != null) {
            ((C2058M) view.getLayoutParams()).f23613c = true;
        }
    }

    public final void B() {
        if (RecyclerView.f6391K0 && y()) {
            throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
        }
        this.f23690t = 0;
        this.f23683m = -1;
        this.f23684n = -1;
        this.f23685o = -1L;
        this.f23687q = -1;
        this.f23693w = 0;
        this.f23688r = null;
        this.f23689s = null;
        ArrayList arrayList = this.f23691u;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f23690t &= -1025;
        this.f23696z = 0;
        this.f23678A = -1;
        RecyclerView.o(this);
    }

    public final void C(boolean z5) {
        int i6;
        int i7 = this.f23693w;
        if (z5) {
            i6 = i7 - 1;
        } else {
            i6 = i7 + 1;
        }
        this.f23693w = i6;
        if (i6 < 0) {
            this.f23693w = 0;
            if (!RecyclerView.f6391K0) {
                toString();
            } else {
                throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            }
        } else if (!z5 && i6 == 1) {
            this.f23690t |= 16;
        } else if (z5 && i6 == 0) {
            this.f23690t &= -17;
        }
        if (RecyclerView.f6392L0) {
            toString();
        }
    }

    public final boolean D() {
        if ((this.f23690t & 128) != 0) {
            return true;
        }
        return false;
    }

    public final boolean E() {
        if ((this.f23690t & 32) != 0) {
            return true;
        }
        return false;
    }

    public final void e(int i6) {
        this.f23690t = i6 | this.f23690t;
    }

    public final int f() {
        RecyclerView recyclerView = this.f23679B;
        if (recyclerView == null) {
            return -1;
        }
        return recyclerView.O(this);
    }

    public final int h() {
        RecyclerView recyclerView;
        AbstractC2049D adapter;
        int O5;
        if (this.f23680C == null || (recyclerView = this.f23679B) == null || (adapter = recyclerView.getAdapter()) == null || (O5 = this.f23679B.O(this)) == -1 || this.f23680C != adapter) {
            return -1;
        }
        return O5;
    }

    public final int j() {
        int i6 = this.f23687q;
        if (i6 == -1) {
            return this.f23683m;
        }
        return i6;
    }

    public final int q() {
        int i6 = this.f23687q;
        if (i6 == -1) {
            return this.f23683m;
        }
        return i6;
    }

    public final List r() {
        ArrayList arrayList;
        if ((this.f23690t & 1024) == 0 && (arrayList = this.f23691u) != null && arrayList.size() != 0) {
            return this.f23692v;
        }
        return f23677D;
    }

    public final boolean s() {
        View view = this.f23681k;
        if (view.getParent() != null && view.getParent() != this.f23679B) {
            return true;
        }
        return false;
    }

    public final boolean t() {
        if ((this.f23690t & 1) != 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String simpleName;
        String str;
        if (getClass().isAnonymousClass()) {
            simpleName = "ViewHolder";
        } else {
            simpleName = getClass().getSimpleName();
        }
        StringBuilder sb = new StringBuilder(simpleName + "{" + Integer.toHexString(hashCode()) + " position=" + this.f23683m + " id=" + this.f23685o + ", oldPos=" + this.f23684n + ", pLpos:" + this.f23687q);
        if (x()) {
            sb.append(" scrap ");
            if (this.f23695y) {
                str = "[changeScrap]";
            } else {
                str = "[attachedScrap]";
            }
            sb.append(str);
        }
        if (u()) {
            sb.append(" invalid");
        }
        if (!t()) {
            sb.append(" unbound");
        }
        if ((this.f23690t & 2) != 0) {
            sb.append(" update");
        }
        if (w()) {
            sb.append(" removed");
        }
        if (D()) {
            sb.append(" ignored");
        }
        if (y()) {
            sb.append(" tmpDetached");
        }
        if (!v()) {
            sb.append(" not recyclable(" + this.f23693w + ")");
        }
        if ((this.f23690t & 512) != 0 || u()) {
            sb.append(" undefined adapter position");
        }
        if (this.f23681k.getParent() == null) {
            sb.append(" no parent");
        }
        sb.append("}");
        return sb.toString();
    }

    public final boolean u() {
        if ((this.f23690t & 4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean v() {
        if ((this.f23690t & 16) == 0) {
            WeakHashMap weakHashMap = O.S.f2213a;
            if (!this.f23681k.hasTransientState()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean w() {
        if ((this.f23690t & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean x() {
        if (this.f23694x != null) {
            return true;
        }
        return false;
    }

    public final boolean y() {
        if ((this.f23690t & 256) != 0) {
            return true;
        }
        return false;
    }

    public final boolean z() {
        if ((this.f23690t & 2) != 0) {
            return true;
        }
        return false;
    }
}
