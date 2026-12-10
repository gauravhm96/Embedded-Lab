SUMMARY = "Gaurav Hello Application"
DESCRIPTION = "Simple C application for Learning Yocto Recipes"

LICENSE = "CLOSED"

SRC_URI = "file://hello.c"

S = "${WORKDIR}"

do_compile(){
	${CC} ${CFLAGS} ${LDFLAGS} hello.c -o gaurav-hello
}

do_install(){
	install -d ${D}${bindir}
	install -m 0755 gaurav-hello ${D}${bindir}/gaurav-hello
}
