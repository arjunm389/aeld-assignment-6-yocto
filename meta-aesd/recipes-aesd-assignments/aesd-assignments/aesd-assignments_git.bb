SUMMARY = "AESD socket server"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://github.com/arjunm389/aeld-assignment-3-and-later.git;protocol=https;branch=main"
SRCREV = "3f5c2902921cd150011045aa1315eda4a1fab037"
PV = "1.0+git"

inherit update-rc.d
INITSCRIPT_NAME = "aesdsocket-start-stop"

EXTRA_OEMAKE = "'CC=${CC}' 'CFLAGS=${CFLAGS} -Wall -pthread' 'LDFLAGS=${LDFLAGS}'"

do_configure () {
	:
}

do_compile () {
	oe_runmake -C ${S}/server
}

do_install () {
	install -d ${D}${bindir}
	install -m 0755 ${S}/server/aesdsocket ${D}${bindir}/
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${S}/server/aesdsocket-start-stop ${D}${sysconfdir}/init.d/
}
