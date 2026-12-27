.class public final Lk2/j;
.super Lk2/o;
.source "SourceFile"


# instance fields
.field public final synthetic o:I

.field public final synthetic p:Ljava/lang/String;

.field public final synthetic q:Lk2/r;


# direct methods
.method public synthetic constructor <init>(Lk2/r;Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p3, p0, Lk2/j;->o:I

    iput-object p1, p0, Lk2/j;->q:Lk2/r;

    iput-object p2, p0, Lk2/j;->p:Ljava/lang/String;

    const/4 p2, 0x1

    invoke-direct {p0, p1, p2}, Lk2/o;-><init>(Lk2/r;Z)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget v0, p0, Lk2/j;->o:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lk2/j;->q:Lk2/r;

    .line 7
    .line 8
    iget-object v0, v0, Lk2/r;->h:Lk2/e;

    .line 9
    .line 10
    invoke-static {v0}, LW1/w;->e(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lk2/j;->p:Ljava/lang/String;

    .line 14
    .line 15
    iget-wide v2, p0, Lk2/o;->l:J

    .line 16
    .line 17
    check-cast v0, Lk2/c;

    .line 18
    .line 19
    invoke-virtual {v0}, Lk2/c;->O()Landroid/os/Parcel;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-virtual {v4, v1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4, v2, v3}, Landroid/os/Parcel;->writeLong(J)V

    .line 27
    .line 28
    .line 29
    const/16 v1, 0x18

    .line 30
    .line 31
    invoke-virtual {v0, v4, v1}, Lk2/c;->Q(Landroid/os/Parcel;I)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_0
    iget-object v0, p0, Lk2/j;->q:Lk2/r;

    .line 36
    .line 37
    iget-object v0, v0, Lk2/r;->h:Lk2/e;

    .line 38
    .line 39
    invoke-static {v0}, LW1/w;->e(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lk2/j;->p:Ljava/lang/String;

    .line 43
    .line 44
    iget-wide v2, p0, Lk2/o;->l:J

    .line 45
    .line 46
    check-cast v0, Lk2/c;

    .line 47
    .line 48
    invoke-virtual {v0}, Lk2/c;->O()Landroid/os/Parcel;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v4, v1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v2, v3}, Landroid/os/Parcel;->writeLong(J)V

    .line 56
    .line 57
    .line 58
    const/16 v1, 0x17

    .line 59
    .line 60
    invoke-virtual {v0, v4, v1}, Lk2/c;->Q(Landroid/os/Parcel;I)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    nop

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method
