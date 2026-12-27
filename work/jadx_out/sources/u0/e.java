package u0;

import android.database.Cursor;
import android.support.v4.media.session.i;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import w4.q;
import x0.C2223c;
import x4.f;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f24256a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f24257b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractSet f24258c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractSet f24259d;

    public e(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        I4.d.e(abstractSet, "foreignKeys");
        this.f24256a = str;
        this.f24257b = map;
        this.f24258c = abstractSet;
        this.f24259d = abstractSet2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x01e2, code lost:
    
        r9 = com.bumptech.glide.d.c(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01e6, code lost:
    
        r3.close();
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final e a(C2223c c2223c, String str) {
        Map b2;
        boolean z5;
        boolean z6;
        Cursor A5 = c2223c.A("PRAGMA table_info(`" + str + "`)");
        try {
            if (A5.getColumnCount() <= 0) {
                b2 = q.f24946k;
                A5.close();
            } else {
                int columnIndex = A5.getColumnIndex("name");
                int columnIndex2 = A5.getColumnIndex("type");
                int columnIndex3 = A5.getColumnIndex("notnull");
                int columnIndex4 = A5.getColumnIndex("pk");
                int columnIndex5 = A5.getColumnIndex("dflt_value");
                f fVar = new f();
                while (A5.moveToNext()) {
                    String string = A5.getString(columnIndex);
                    String string2 = A5.getString(columnIndex2);
                    if (A5.getInt(columnIndex3) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    int i6 = A5.getInt(columnIndex4);
                    String string3 = A5.getString(columnIndex5);
                    I4.d.d(string, "name");
                    I4.d.d(string2, "type");
                    fVar.put(string, new a(i6, 2, string, string2, string3, z5));
                }
                b2 = fVar.b();
                A5.close();
            }
            A5 = c2223c.A("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = A5.getColumnIndex("id");
                int columnIndex7 = A5.getColumnIndex("seq");
                int columnIndex8 = A5.getColumnIndex("table");
                int columnIndex9 = A5.getColumnIndex("on_delete");
                int columnIndex10 = A5.getColumnIndex("on_update");
                List B5 = i.B(A5);
                A5.moveToPosition(-1);
                x4.i iVar = new x4.i();
                while (A5.moveToNext()) {
                    if (A5.getInt(columnIndex7) == 0) {
                        int i7 = A5.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i8 = columnIndex6;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : B5) {
                            int i9 = columnIndex7;
                            List list = B5;
                            if (((c) obj).f24248k == i7) {
                                arrayList3.add(obj);
                            }
                            columnIndex7 = i9;
                            B5 = list;
                        }
                        int i10 = columnIndex7;
                        List list2 = B5;
                        int size = arrayList3.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj2 = arrayList3.get(i11);
                            i11++;
                            c cVar = (c) obj2;
                            arrayList.add(cVar.f24250m);
                            arrayList2.add(cVar.f24251n);
                            arrayList3 = arrayList3;
                        }
                        String string4 = A5.getString(columnIndex8);
                        I4.d.d(string4, "cursor.getString(tableColumnIndex)");
                        String string5 = A5.getString(columnIndex9);
                        I4.d.d(string5, "cursor.getString(onDeleteColumnIndex)");
                        String string6 = A5.getString(columnIndex10);
                        I4.d.d(string6, "cursor.getString(onUpdateColumnIndex)");
                        iVar.add(new b(string4, string5, string6, arrayList, arrayList2));
                        columnIndex6 = i8;
                        columnIndex7 = i10;
                        B5 = list2;
                    }
                }
                x4.i c6 = com.bumptech.glide.d.c(iVar);
                A5.close();
                A5 = c2223c.A("PRAGMA index_list(`" + str + "`)");
                try {
                    int columnIndex11 = A5.getColumnIndex("name");
                    int columnIndex12 = A5.getColumnIndex("origin");
                    int columnIndex13 = A5.getColumnIndex("unique");
                    x4.i iVar2 = null;
                    if (columnIndex11 != -1 && columnIndex12 != -1 && columnIndex13 != -1) {
                        x4.i iVar3 = new x4.i();
                        while (true) {
                            if (!A5.moveToNext()) {
                                break;
                            }
                            if ("c".equals(A5.getString(columnIndex12))) {
                                String string7 = A5.getString(columnIndex11);
                                if (A5.getInt(columnIndex13) == 1) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                I4.d.d(string7, "name");
                                d C2 = i.C(c2223c, string7, z6);
                                if (C2 == null) {
                                    A5.close();
                                    break;
                                }
                                iVar3.add(C2);
                            }
                        }
                        return new e(str, b2, c6, iVar2);
                    }
                    A5.close();
                    return new e(str, b2, c6, iVar2);
                } finally {
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final boolean equals(Object obj) {
        AbstractSet abstractSet;
        if (this != obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                if (!this.f24256a.equals(eVar.f24256a) || !this.f24257b.equals(eVar.f24257b) || !I4.d.a(this.f24258c, eVar.f24258c)) {
                    return false;
                }
                AbstractSet abstractSet2 = this.f24259d;
                if (abstractSet2 != null && (abstractSet = eVar.f24259d) != null) {
                    return abstractSet2.equals(abstractSet);
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f24258c.hashCode() + ((this.f24257b.hashCode() + (this.f24256a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.f24256a + "', columns=" + this.f24257b + ", foreignKeys=" + this.f24258c + ", indices=" + this.f24259d + '}';
    }
}
