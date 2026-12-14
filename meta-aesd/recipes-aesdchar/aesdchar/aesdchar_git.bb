# See https://git.yoctoproject.org/poky/tree/meta/files/common-licenses
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"


FILESEXTRAPATHS:prepend := "${THISDIR}/../files:"

SRC_URI = "git://github.com/YassineOABA/aeld-assignment-3-and-later.git;protocol=https;nobranch=1 \
           file://aesdchar_init \
           "

PV = "1.0+git${SRCPV}"

SRCREV = "b92232e46d30db2f5e61c074b686fc831b99d122"

S = "${UNPACKDIR}/${BP}/aesd-char-driver"

inherit module update-rc.d

FILES:${PN} += "${sysconfdir}/init.d/aesdchar_init"

EXTRA_OEMAKE += "KERNELDIR=${STAGING_KERNEL_DIR}"

INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME = "aesdchar_init"
INITSCRIPT_PARAMS = "defaults 99"

do_install:append() {
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${UNPACKDIR}/aesdchar_init ${D}${sysconfdir}/init.d/aesdchar_init
}

