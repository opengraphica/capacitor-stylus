import { Stylus } from '@opengraphica/capacitor-stylus';

window.testEcho = () => {
    const inputValue = document.getElementById("echoInput").value;
    Stylus.echo({ value: inputValue })
}
