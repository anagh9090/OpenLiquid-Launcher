.class public final LP3/l;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;

.field public final f:I

.field public final g:Ljava/lang/String;

.field public final h:I

.field public final i:I

.field public final j:I

.field public final k:I

.field public final l:I

.field public final m:I

.field public final n:I

.field public final o:I

.field public final p:I

.field public final q:I

.field public final r:I

.field public final s:I

.field public final t:I

.field public final u:I

.field public final v:I

.field public final w:Z

.field public final x:I

.field public final y:I

.field public final z:J


# direct methods
.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;IIIIIIIIIIZII)V
    .locals 27

    const-wide/16 v25, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/16 v11, 0x32

    const/16 v12, 0x3e

    const/16 v14, 0x2d

    const/16 v19, 0x0

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v7, p5

    move/from16 v9, p6

    move/from16 v13, p7

    move/from16 v15, p8

    move/from16 v16, p9

    move/from16 v17, p10

    move/from16 v18, p11

    move/from16 v20, p12

    move/from16 v21, p13

    move/from16 v22, p14

    move/from16 v23, p15

    move/from16 v24, p16

    .line 1
    invoke-direct/range {v0 .. v26}, LP3/l;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;IIIIIIIIIIIIIIIZIIJ)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;IIIIIIIIIIIIIIIZIIJ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LP3/l;->a:Ljava/lang/String;

    .line 4
    iput p2, p0, LP3/l;->b:I

    .line 5
    iput-object p3, p0, LP3/l;->c:Ljava/lang/String;

    .line 6
    iput-object p4, p0, LP3/l;->d:Ljava/lang/String;

    .line 7
    iput-object p1, p0, LP3/l;->e:Ljava/lang/String;

    .line 8
    iput p5, p0, LP3/l;->f:I

    .line 9
    iput-object p6, p0, LP3/l;->g:Ljava/lang/String;

    .line 10
    iput p7, p0, LP3/l;->h:I

    .line 11
    iput p8, p0, LP3/l;->i:I

    .line 12
    iput p9, p0, LP3/l;->j:I

    .line 13
    iput p10, p0, LP3/l;->k:I

    .line 14
    iput p11, p0, LP3/l;->l:I

    .line 15
    iput p12, p0, LP3/l;->m:I

    .line 16
    iput p13, p0, LP3/l;->n:I

    .line 17
    iput p14, p0, LP3/l;->o:I

    .line 18
    iput p15, p0, LP3/l;->p:I

    const/high16 p1, -0x1000000

    or-int p1, p16, p1

    .line 19
    iput p1, p0, LP3/l;->q:I

    move/from16 p1, p17

    .line 20
    iput p1, p0, LP3/l;->r:I

    move/from16 p1, p18

    .line 21
    iput p1, p0, LP3/l;->s:I

    move/from16 p1, p19

    .line 22
    iput p1, p0, LP3/l;->t:I

    move/from16 p1, p20

    .line 23
    iput p1, p0, LP3/l;->u:I

    move/from16 p1, p21

    .line 24
    iput p1, p0, LP3/l;->v:I

    move/from16 p1, p22

    .line 25
    iput-boolean p1, p0, LP3/l;->w:Z

    move/from16 p1, p23

    .line 26
    iput p1, p0, LP3/l;->x:I

    move/from16 p1, p24

    .line 27
    iput p1, p0, LP3/l;->y:I

    move-wide/from16 p1, p25

    .line 28
    iput-wide p1, p0, LP3/l;->z:J

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LP3/l;->g:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v1, "bg_theme_"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, LP3/l;->a:Ljava/lang/String;

    .line 18
    .line 19
    const-string v2, ".webp"

    .line 20
    .line 21
    invoke-static {v0, v1, v2}, Lcom/google/android/gms/internal/ads/Up;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget v0, p0, LP3/l;->f:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LP3/l;->g:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget v0, p0, LP3/l;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method
