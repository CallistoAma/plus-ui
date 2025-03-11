const icons: string[] = [];
const modules = import.meta.glob('@/assets/chartIcons/*.svg');
for (const path in modules) {
  const p = path.split('assets/chartIcons/')[1].split('.svg')[0];
  icons.push(p);
}
console.log(icons)
export default icons;
